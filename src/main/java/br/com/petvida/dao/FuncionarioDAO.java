package br.com.petvida.dao;

import br.com.petvida.dto.FuncionarioDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    private static final String COLUNAS = """
            codigo, nome, cpf, telefone, endereco,
            cargo, salario, codigo_setor, codigo_cargo
            """;

    // converter resultset para DTO
    private FuncionarioDTO criarDTO(ResultSet rs) throws SQLException {
        FuncionarioDTO funcionario = new FuncionarioDTO(
                rs.getInt("codigo"),
                rs.getString("nome"),
                rs.getString("cpf"),
                rs.getString("telefone"),
                rs.getString("cargo"),
                rs.getBigDecimal("salario"),
                rs.getInt("codigo_setor")
        );

        funcionario.setCodigoCargo(
                (Integer) rs.getObject("codigo_cargo")
        );
        funcionario.setEndereco(rs.getString("endereco"));
        return funcionario;
    }

    public List<FuncionarioDTO> listarFuncionarios() throws SQLException {
        List<FuncionarioDTO> funcionarios = new ArrayList<>();

        String sql = "SELECT " + COLUNAS + " FROM funcionario ORDER BY nome";

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                funcionarios.add(criarDTO(rs));
            }
        }
        return funcionarios;
    }

    public List<FuncionarioDTO> listarFuncionariosComCargo()
            throws SQLException {
        return listarFuncionarios();
    }

    public FuncionarioDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM funcionario WHERE codigo = ?";

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarDTO(rs);
                }
            }
        }
        return null;
    }

    public FuncionarioDTO buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM funcionario WHERE cpf = ?";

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

    public void cadastrarFuncionario(FuncionarioDTO funcionario)
            throws SQLException {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário não pode ser nulo.");
        }

        String sql = """
                INSERT INTO funcionario
                    (codigo, nome, cpf, telefone, endereco,
                     cargo, salario, codigo_setor, codigo_cargo)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = ConexaoMySQL.conectar()) {
            CargoValidado cargo = resolverCargo(conexao, funcionario);

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setInt(1, funcionario.getCodigo());
                stmt.setString(2, funcionario.getNome());
                stmt.setString(3, funcionario.getCpf());
                stmt.setString(4, funcionario.getTelefone());
                stmt.setString(5, funcionario.getEndereco());
                stmt.setString(6, cargo.nome());
                stmt.setBigDecimal(7, funcionario.getSalario());
                stmt.setInt(8, funcionario.getCodigoSetor());
                stmt.setInt(9, cargo.codigo());
                stmt.executeUpdate();
            }
        }
    }

    public boolean atualizarFuncionario(FuncionarioDTO funcionario)
            throws SQLException {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário não pode ser nulo.");
        }

        String sql = """
                UPDATE funcionario
                   SET nome = ?,
                       cpf = ?,
                       telefone = ?,
                       endereco = ?,
                       cargo = ?,
                       salario = ?,
                       codigo_setor = ?,
                       codigo_cargo = ?
                 WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar()) {
            CargoValidado cargo = resolverCargo(conexao, funcionario);

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1, funcionario.getNome());
                stmt.setString(2, funcionario.getCpf());
                stmt.setString(3, funcionario.getTelefone());
                stmt.setString(4, funcionario.getEndereco());
                stmt.setString(5, cargo.nome());
                stmt.setBigDecimal(6, funcionario.getSalario());
                stmt.setInt(7, funcionario.getCodigoSetor());
                stmt.setInt(8, cargo.codigo());
                stmt.setInt(9, funcionario.getCodigo());
                return stmt.executeUpdate() > 0;
            }
        }
    }

    public boolean excluirFuncionario(int codigo) throws SQLException {
        String sql = "DELETE FROM funcionario WHERE codigo = ?";

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate() > 0;
        }
    }

    private CargoValidado resolverCargo(Connection conexao,
                                       FuncionarioDTO funcionario)
            throws SQLException {
        Integer codigoCargo = funcionario.getCodigoCargo();
        String nomeCargo = funcionario.getCargo() == null
                ? null : funcionario.getCargo().trim();

        if (codigoCargo == null && (nomeCargo == null || nomeCargo.isBlank())) {
            throw new SQLException("Informe um cargo cadastrado para o funcionário.");
        }

        String sql = codigoCargo != null
                ? "SELECT codigo, nome FROM cargo WHERE codigo = ?"
                : "SELECT codigo, nome FROM cargo WHERE nome = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            if (codigoCargo != null) {
                stmt.setInt(1, codigoCargo);
            } else {
                stmt.setString(1, nomeCargo);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException(
                            "Cargo não cadastrado: "
                            + (codigoCargo == null ? nomeCargo : codigoCargo)
                    );
                }

                int codigoEncontrado = rs.getInt("codigo");
                String nomeEncontrado = rs.getString("nome");

                if (nomeCargo != null && !nomeCargo.isBlank()
                        && !nomeEncontrado.equalsIgnoreCase(nomeCargo)) {
                    throw new SQLException(
                            "O nome do cargo não corresponde ao código informado."
                    );
                }
                return new CargoValidado(codigoEncontrado, nomeEncontrado);
            }
        }
    }

    private record CargoValidado(int codigo, String nome) {
    }
}