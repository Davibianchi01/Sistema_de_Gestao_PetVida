package br.com.petvida.dao;

import br.com.petvida.dto.HistoricoConsultaDTO;
import br.com.petvida.dto.HistoricoVacinaDTO;
import br.com.petvida.dto.HistoricoProcedimentoDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class HistoricoAnimalDAO {

    // listar consultas do animal
    public List<HistoricoConsultaDTO> listarConsultas(int codigoAnimal)
            throws SQLException {

        List<HistoricoConsultaDTO> consultas = new ArrayList<>();

        String sql = """
                SELECT
                    c.codigo,
                    c.data_consulta,
                    c.horario,
                    f.nome AS veterinario,
                    c.diagnostico,
                    c.valor
                FROM consulta c
                INNER JOIN funcionario f
                    ON c.codigo_veterinario = f.codigo
                WHERE c.codigo_animal = ?
                ORDER BY c.data_consulta DESC,
                         c.horario DESC,
                         c.codigo DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigoAnimal);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Date dataSQL = rs.getDate("data_consulta");
                    Time horaSQL = rs.getTime("horario");

                    LocalDate data = dataSQL == null
                            ? null : dataSQL.toLocalDate();

                    LocalTime horario = horaSQL == null
                            ? null : horaSQL.toLocalTime();

                    HistoricoConsultaDTO consulta =
                            new HistoricoConsultaDTO(
                                    rs.getInt("codigo"),
                                    data,
                                    horario,
                                    rs.getString("veterinario"),
                                    rs.getString("diagnostico"),
                                    rs.getBigDecimal("valor")
                            );

                    consultas.add(consulta);
                }
            }
        }

        return consultas;
    }

    // listar vacinas do animal
    public List<HistoricoVacinaDTO> listarVacinas(int codigoAnimal)
            throws SQLException {

        List<HistoricoVacinaDTO> vacinas = new ArrayList<>();

        String sql = """
                SELECT
                    v.codigo,
                    v.nome,
                    v.fabricante,
                    av.data_aplicacao,
                    v.valor
                FROM animal_vacina av
                INNER JOIN vacina v
                    ON av.codigo_vacina = v.codigo
                WHERE av.codigo_animal = ?
                ORDER BY av.data_aplicacao DESC,
                         v.nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigoAnimal);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Date dataSQL = rs.getDate("data_aplicacao");

                    LocalDate data = dataSQL == null
                            ? null : dataSQL.toLocalDate();

                    HistoricoVacinaDTO vacina =
                            new HistoricoVacinaDTO(
                                    rs.getInt("codigo"),
                                    rs.getString("nome"),
                                    rs.getString("fabricante"),
                                    data,
                                    rs.getBigDecimal("valor")
                            );

                    vacinas.add(vacina);
                }
            }
        }

        return vacinas;
    }

    // listar procedimentos do animal
    public List<HistoricoProcedimentoDTO> listarProcedimentos(
            int codigoAnimal) throws SQLException {

        List<HistoricoProcedimentoDTO> procedimentos =
                new ArrayList<>();

        String sql = """
                SELECT
                    pr.codigo,
                    c.data_consulta,
                    p.nome AS procedimento,
                    pr.quantidade,
                    pr.valor_unitario,
                    pr.observacao
                FROM procedimento_realizado pr
                INNER JOIN consulta c
                    ON pr.codigo_consulta = c.codigo
                INNER JOIN procedimento p
                    ON pr.codigo_procedimento = p.codigo
                WHERE c.codigo_animal = ?
                ORDER BY c.data_consulta DESC,
                         pr.codigo DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigoAnimal);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Date dataSQL = rs.getDate("data_consulta");

                    LocalDate data = dataSQL == null
                            ? null : dataSQL.toLocalDate();

                    HistoricoProcedimentoDTO procedimento =
                            new HistoricoProcedimentoDTO(
                                    rs.getInt("codigo"),
                                    data,
                                    rs.getString("procedimento"),
                                    rs.getInt("quantidade"),
                                    rs.getBigDecimal("valor_unitario"),
                                    rs.getString("observacao")
                            );

                    procedimentos.add(procedimento);
                }
            }
        }

        return procedimentos;
    }
}