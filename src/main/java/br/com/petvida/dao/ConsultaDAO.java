package br.com.petvida.dao;

import br.com.petvida.dto.ConsultaDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    // converter resultset em DTO
    private ConsultaDTO criarDTO(ResultSet rs)
            throws SQLException {

        Date data = rs.getDate("data_consulta");
        Time hora = rs.getTime("horario");

        return new ConsultaDTO(
                rs.getInt("codigo"),
                data != null ? data.toLocalDate() : null,
                hora != null ? hora.toLocalTime() : null,
                rs.getInt("codigo_animal"),
                rs.getInt("codigo_veterinario"),
                rs.getString("diagnostico"),
                rs.getBigDecimal("valor")
        );
    }

    // listar consultas
    public List<ConsultaDTO> listarConsultas()
            throws SQLException {

        List<ConsultaDTO> consultas = new ArrayList<>();

        String sql = """
                SELECT codigo, data_consulta, horario,
                       codigo_animal, codigo_veterinario,
                       diagnostico, valor
                FROM consulta
                ORDER BY data_consulta DESC, horario DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                consultas.add(criarDTO(rs));
            }
        }

        return consultas;
    }

    // buscar consultas por codigo
    public ConsultaDTO buscarPorCodigo(int codigo)
            throws SQLException {

        String sql = """
                SELECT codigo, data_consulta, horario,
                       codigo_animal, codigo_veterinario,
                       diagnostico, valor
                FROM consulta
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return criarDTO(rs);
                }
            }
        }

        return null;
    }

    // cadastrar consulta
    public void cadastrarConsulta(ConsultaDTO consulta)
            throws SQLException {

        String sql = """
                INSERT INTO consulta
                (codigo, data_consulta, horario,
                 codigo_animal, codigo_veterinario,
                 diagnostico, valor)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, consulta.getCodigo());

            stmt.setDate(2,
                    Date.valueOf(consulta.getDataConsulta()));

            stmt.setTime(3,
                    Time.valueOf(consulta.getHorario()));

            stmt.setInt(4, consulta.getCodigoAnimal());
            stmt.setInt(5, consulta.getCodigoVeterinario());
            stmt.setString(6, consulta.getDiagnostico());
            stmt.setBigDecimal(7, consulta.getValor());

            stmt.executeUpdate();
        }
    }

    // atualizar consulta
    public boolean atualizarConsulta(ConsultaDTO consulta)
            throws SQLException {

        String sql = """
                UPDATE consulta
                SET data_consulta = ?,
                    horario = ?,
                    codigo_animal = ?,
                    codigo_veterinario = ?,
                    diagnostico = ?,
                    valor = ?
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setDate(1,
                    Date.valueOf(consulta.getDataConsulta()));

            stmt.setTime(2,
                    Time.valueOf(consulta.getHorario()));

            stmt.setInt(3, consulta.getCodigoAnimal());
            stmt.setInt(4, consulta.getCodigoVeterinario());
            stmt.setString(5, consulta.getDiagnostico());
            stmt.setBigDecimal(6, consulta.getValor());
            stmt.setInt(7, consulta.getCodigo());

            return stmt.executeUpdate() > 0;
        }
    }

    // excluir consulta
    public boolean excluirConsulta(int codigo)
            throws SQLException {

        String sql = """
                DELETE FROM consulta
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            return stmt.executeUpdate() > 0;
        }
    }
}