package br.com.petvida.dao;

import br.com.petvida.dto.TutorDTO;
import br.com.petvida.util.ConexaoMySQL;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TutorDAO {


    // listar todos os tutores
    public List<TutorDTO> listarTutores() throws SQLException {

        List<TutorDTO> tutores = new ArrayList<>();

        String sql = """
                SELECT cpf, nome, telefone, endereco, data_cadastro
                FROM cliente
                ORDER BY nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                TutorDTO tutor = criarDTO(rs);

                tutores.add(tutor);
            }
        }

        return tutores;
    }

    // buscar tutor pelo CPF
    public TutorDTO buscarPorCpf(String cpf) throws SQLException {

        String sql = """
                SELECT cpf, nome, telefone, endereco, data_cadastro
                FROM cliente
                WHERE cpf = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, cpf);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    return criarDTO(rs);
                }
            }
        }

        return null;
    }

    // cadastrar novo tutor
    public void cadastrarTutor(TutorDTO tutor) throws SQLException {

        String sql = """
                INSERT INTO cliente
                (cpf, nome, endereco, telefone, data_cadastro)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, tutor.getCpf());
            stmt.setString(2, tutor.getNome());
            stmt.setString(3, tutor.getEndereco());
            stmt.setString(4, tutor.getTelefone());
            LocalDate dataCadastro = tutor.getDataCadastro() != null
                    ? tutor.getDataCadastro() : LocalDate.now();
            stmt.setDate(5, Date.valueOf(dataCadastro));

            stmt.executeUpdate();
        }
    }

    // atualizar dados do tutor
    public boolean atualizarTutor(TutorDTO tutor) throws SQLException {

        String sql = """
                UPDATE cliente
                SET nome = ?, endereco = ?, telefone = ?
                WHERE cpf = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, tutor.getNome());
            stmt.setString(2, tutor.getEndereco());
            stmt.setString(3, tutor.getTelefone());
            stmt.setString(4, tutor.getCpf());

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;
        }
    }

    // mantém também a data original do cadastro.
    private TutorDTO criarDTO(ResultSet rs) throws SQLException {
        TutorDTO tutor = new TutorDTO(
                rs.getString("cpf"),
                rs.getString("nome"),
                rs.getString("telefone"),
                rs.getString("endereco")
        );
        Date data = rs.getDate("data_cadastro");
        if (data != null) {
            tutor.setDataCadastro(data.toLocalDate());
        }
        return tutor;
    }

    public boolean excluirTutor(String cpf) throws SQLException {

        String sql = """
                DELETE FROM cliente
                WHERE cpf = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, cpf);

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;
        }
    }
}