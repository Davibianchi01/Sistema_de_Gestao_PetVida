package br.com.petvida.dao;

import br.com.petvida.dto.AnimalDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    // listar todos os animais
    public List<AnimalDTO> listarAnimais() throws SQLException {

        List<AnimalDTO> animais = new ArrayList<>();

        String sql = """
                SELECT codigo, nome, especie, raca,
                       sexo, data_nascimento, peso, cpf_tutor,
                       codigo_especie, codigo_raca
                FROM animal
                ORDER BY codigo
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                animais.add(converterParaDTO(rs));
            }
        }

        return animais;
    }

    // buscar animal por codigo
    public AnimalDTO buscarPorCodigo(int codigo)
            throws SQLException {

        String sql = """
                SELECT codigo, nome, especie, raca,
                       sexo, data_nascimento, peso, cpf_tutor,
                       codigo_especie, codigo_raca
                FROM animal
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return converterParaDTO(rs);
                }
            }
        }

        return null;
    }

    // cadastrar animal
    public void cadastrarAnimal(AnimalDTO animal)
            throws SQLException {

        String sql = """
                INSERT INTO animal
                (codigo, nome, especie, raca, sexo,
                 data_nascimento, peso, cpf_tutor,
                 codigo_especie, codigo_raca)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = ConexaoMySQL.conectar()) {

            Classificacao classificacao =
                    resolverClassificacao(conexao, animal);

            try (PreparedStatement stmt =
                         conexao.prepareStatement(sql)) {

                stmt.setInt(1, animal.getCodigo());
                stmt.setString(2, animal.getNome());

                stmt.setString(3, classificacao.nomeEspecie());
                stmt.setString(4, classificacao.nomeRaca());

                stmt.setString(5, animal.getSexo());

                definirData(stmt, 6, animal.getDataNascimento());

                stmt.setBigDecimal(7, animal.getPeso());
                stmt.setString(8, animal.getCpfTutor());

                stmt.setInt(9, classificacao.codigoEspecie());
                stmt.setInt(10, classificacao.codigoRaca());

                stmt.executeUpdate();
            }
        }
    }

    // atualizar animal
    public boolean atualizarAnimal(AnimalDTO animal)
            throws SQLException {

        String sql = """
                UPDATE animal
                SET nome = ?,
                    especie = ?,
                    raca = ?,
                    sexo = ?,
                    data_nascimento = ?,
                    peso = ?,
                    cpf_tutor = ?,
                    codigo_especie = ?,
                    codigo_raca = ?
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar()) {

            Classificacao classificacao =
                    resolverClassificacao(conexao, animal);

            try (PreparedStatement stmt =
                         conexao.prepareStatement(sql)) {

                stmt.setString(1, animal.getNome());

                stmt.setString(2, classificacao.nomeEspecie());
                stmt.setString(3, classificacao.nomeRaca());

                stmt.setString(4, animal.getSexo());

                definirData(stmt, 5, animal.getDataNascimento());

                stmt.setBigDecimal(6, animal.getPeso());
                stmt.setString(7, animal.getCpfTutor());

                stmt.setInt(8, classificacao.codigoEspecie());
                stmt.setInt(9, classificacao.codigoRaca());

                stmt.setInt(10, animal.getCodigo());

                return stmt.executeUpdate() > 0;
            }
        }
    }

    // EXCLUIR ANIMAL
    // Preserva animais com historico de consultas ou vacinas
    public boolean excluirAnimal(int codigo)
            throws SQLException {

        String sql = """
                DELETE FROM animal
                WHERE codigo = ?
                  AND NOT EXISTS (
                      SELECT 1
                      FROM consulta
                      WHERE codigo_animal = ?
                  )
                  AND NOT EXISTS (
                      SELECT 1
                      FROM animal_vacina
                      WHERE codigo_animal = ?
                  )
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.setInt(2, codigo);
            stmt.setInt(3, codigo);

            return stmt.executeUpdate() > 0;
        }
    }

    // CONVERTER RESULTADO DO MYSQL PARA DTO
    private AnimalDTO converterParaDTO(ResultSet rs)
            throws SQLException {

        Date dataSQL = rs.getDate("data_nascimento");

        LocalDate dataNascimento = dataSQL == null
                ? null
                : dataSQL.toLocalDate();

        AnimalDTO animal = new AnimalDTO(
                rs.getInt("codigo"),
                rs.getString("nome"),
                rs.getString("especie"),
                rs.getString("raca"),
                rs.getString("sexo"),
                dataNascimento,
                rs.getBigDecimal("peso"),
                rs.getString("cpf_tutor")
        );

        animal.setCodigoEspecie(
                (Integer) rs.getObject("codigo_especie")
        );

        animal.setCodigoRaca(
                (Integer) rs.getObject("codigo_raca")
        );

        return animal;
    }

    // RESOLVER OS CODIGOS DE ESPECIE E RACA
    // UTILIZANDO OS CADASTROS DO MYSQL
    private Classificacao resolverClassificacao(
            Connection conexao,
            AnimalDTO animal) throws SQLException {

        if (animal == null) {
            throw new IllegalArgumentException(
                    "O animal não pode ser nulo.");
        }

        Integer codigoEspecie = animal.getCodigoEspecie();
        Integer codigoRaca = animal.getCodigoRaca();

        String nomeEspecie = animal.getEspecie();
        String nomeRaca = animal.getRaca();

        // BUSCAR ESPECIE
        String sqlEspecie = codigoEspecie != null
                ? "SELECT codigo, nome FROM especie WHERE codigo = ?"
                : "SELECT codigo, nome FROM especie WHERE nome = ?";

        int especieEncontrada;
        String especieCadastrada;

        try (PreparedStatement stmt =
                     conexao.prepareStatement(sqlEspecie)) {

            if (codigoEspecie != null) {
                stmt.setInt(1, codigoEspecie);
            } else {
                stmt.setString(1, nomeEspecie == null
                        ? null
                        : nomeEspecie.trim());
            }

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException(
                            "Espécie não cadastrada: " + nomeEspecie);
                }

                especieEncontrada = rs.getInt("codigo");
                especieCadastrada = rs.getString("nome");
            }
        }

        if (nomeEspecie != null && !nomeEspecie.isBlank()
                && !especieCadastrada.equalsIgnoreCase(
                nomeEspecie.trim())) {

            throw new SQLException(
                    "O nome da espécie não corresponde ao código.");
        }

        // BUSCAR RACA DENTRO DA ESPECIE
        String sqlRaca = codigoRaca != null
                ? """
                  SELECT codigo, nome
                  FROM raca
                  WHERE codigo = ?
                    AND codigo_especie = ?
                  """
                : """
                  SELECT codigo, nome
                  FROM raca
                  WHERE nome = ?
                    AND codigo_especie = ?
                  """;

        int racaEncontrada;
        String racaCadastrada;

        try (PreparedStatement stmt =
                     conexao.prepareStatement(sqlRaca)) {

            if (codigoRaca != null) {
                stmt.setInt(1, codigoRaca);
            } else {
                stmt.setString(1, nomeRaca == null
                        ? null
                        : nomeRaca.trim());
            }

            stmt.setInt(2, especieEncontrada);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException(
                            "Raça não cadastrada para a espécie: "
                                    + nomeRaca);
                }

                racaEncontrada = rs.getInt("codigo");
                racaCadastrada = rs.getString("nome");
            }
        }

        if (nomeRaca != null && !nomeRaca.isBlank()
                && !racaCadastrada.equalsIgnoreCase(
                nomeRaca.trim())) {

            throw new SQLException(
                    "O nome da raça não corresponde ao código.");
        }

        return new Classificacao(
                especieEncontrada,
                racaEncontrada,
                especieCadastrada,
                racaCadastrada
        );
    }

    // CONVERTER DATA, INCLUSIVE QUANDO NULA
    private void definirData(
            PreparedStatement stmt,
            int indice,
            LocalDate data) throws SQLException {

        if (data == null) {
            stmt.setNull(indice, Types.DATE);
        } else {
            stmt.setDate(indice, Date.valueOf(data));
        }
    }

    // REPRESENTA A CLASSIFICACAO VALIDADA
    private record Classificacao(
            int codigoEspecie,
            int codigoRaca,
            String nomeEspecie,
            String nomeRaca
    ) {
    }
}