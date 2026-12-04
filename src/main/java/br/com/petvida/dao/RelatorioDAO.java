package br.com.petvida.dao;

import br.com.petvida.dto.AnimalMaisAtendidoDTO;
import br.com.petvida.dto.AnimaisPorEspecieDTO;
import br.com.petvida.dto.ConsultasPeriodoDTO;
import br.com.petvida.dto.ConsultasVeterinarioDTO;
import br.com.petvida.dto.FaturamentoMensalDTO;
import br.com.petvida.dto.FormaPagamentoDTO;
import br.com.petvida.dto.PagamentoDetalhadoDTO;
import br.com.petvida.dto.ProcedimentoMaisRealizadoDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    // apenas valores efetivamente registrados em pagamento
    public List<FaturamentoMensalDTO> listarFaturamentoMensal()
            throws SQLException {

        List<FaturamentoMensalDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    DATE_FORMAT(data_pagamento, '%Y-%m') AS mes,
                    COUNT(*) AS quantidade_pagamentos,
                    SUM(valor) AS faturamento
                FROM pagamento
                GROUP BY DATE_FORMAT(data_pagamento, '%Y-%m')
                ORDER BY mes
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new FaturamentoMensalDTO(
                        rs.getString("mes"),
                        rs.getInt("quantidade_pagamentos"),
                        rs.getBigDecimal("faturamento")
                ));
            }
        }

        return resultados;
    }

    // quantidade e soma dos valores por forma
    public List<FormaPagamentoDTO> listarFormasPagamento()
            throws SQLException {

        List<FormaPagamentoDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    forma_pagamento,
                    COUNT(*) AS quantidade,
                    SUM(valor) AS total_recebido
                FROM pagamento
                GROUP BY forma_pagamento
                ORDER BY total_recebido DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new FormaPagamentoDTO(
                        rs.getString("forma_pagamento"),
                        rs.getInt("quantidade"),
                        rs.getBigDecimal("total_recebido")
                ));
            }
        }

        return resultados;
    }

    // informa animal, veterinario e consulta
    public List<PagamentoDetalhadoDTO> listarPagamentosDetalhados()
            throws SQLException {

        List<PagamentoDetalhadoDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    p.codigo AS codigo_pagamento,
                    p.data_pagamento,
                    a.nome AS animal,
                    f.nome AS veterinario,
                    p.codigo_consulta,
                    p.valor,
                    p.forma_pagamento
                FROM pagamento p
                INNER JOIN consulta c
                    ON p.codigo_consulta = c.codigo
                INNER JOIN animal a
                    ON c.codigo_animal = a.codigo
                INNER JOIN funcionario f
                    ON c.codigo_veterinario = f.codigo
                ORDER BY p.data_pagamento DESC, p.codigo DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Date dataSQL = rs.getDate("data_pagamento");

                resultados.add(new PagamentoDetalhadoDTO(
                        rs.getInt("codigo_pagamento"),
                        dataSQL != null ? dataSQL.toLocalDate() : null,
                        rs.getString("animal"),
                        rs.getString("veterinario"),
                        rs.getInt("codigo_consulta"),
                        rs.getBigDecimal("valor"),
                        rs.getString("forma_pagamento")
                ));
            }
        }

        return resultados;
    }

    // usa o funcionario associado a cada consulta.
    public List<ConsultasVeterinarioDTO> listarConsultasPorVeterinario()
            throws SQLException {

        List<ConsultasVeterinarioDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    f.codigo AS codigo_veterinario,
                    f.nome AS veterinario,
                    COUNT(c.codigo) AS total_consultas
                FROM consulta c
                INNER JOIN funcionario f
                    ON c.codigo_veterinario = f.codigo
                GROUP BY f.codigo, f.nome
                ORDER BY total_consultas DESC, f.nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new ConsultasVeterinarioDTO(
                        rs.getInt("codigo_veterinario"),
                        rs.getString("veterinario"),
                        rs.getInt("total_consultas")
                ));
            }
        }

        return resultados;
    }

    // soma somente o valor da tabela consulta.
    public List<ConsultasPeriodoDTO> listarConsultasPorPeriodo(
            LocalDate dataInicial, LocalDate dataFinal) throws SQLException {

        List<ConsultasPeriodoDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    DATE_FORMAT(data_consulta, '%Y-%m') AS mes,
                    COUNT(*) AS quantidade_consultas,
                    SUM(valor) AS valor_total
                FROM consulta
                WHERE data_consulta BETWEEN ? AND ?
                GROUP BY DATE_FORMAT(data_consulta, '%Y-%m')
                ORDER BY mes
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(dataInicial));
            stmt.setDate(2, java.sql.Date.valueOf(dataFinal));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resultados.add(new ConsultasPeriodoDTO(
                            rs.getString("mes"),
                            rs.getInt("quantidade_consultas"),
                            rs.getBigDecimal("valor_total")
                    ));
                }
            }
        }

        return resultados;
    }

    // busca o nome da especie pela chave estrangeira.
    public List<AnimalMaisAtendidoDTO> listarAnimaisMaisAtendidos()
            throws SQLException {

        List<AnimalMaisAtendidoDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    a.codigo AS codigo_animal,
                    a.nome AS animal,
                    e.nome AS especie,
                    COUNT(c.codigo) AS total_consultas
                FROM animal a
                INNER JOIN especie e
                    ON a.codigo_especie = e.codigo
                INNER JOIN consulta c
                    ON a.codigo = c.codigo_animal
                GROUP BY a.codigo, a.nome, e.nome
                ORDER BY total_consultas DESC, a.nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new AnimalMaisAtendidoDTO(
                        rs.getInt("codigo_animal"),
                        rs.getString("animal"),
                        rs.getString("especie"),
                        rs.getInt("total_consultas")
                ));
            }
        }

        return resultados;
    }

    // quantidade e valor total por procedimento.
    public List<ProcedimentoMaisRealizadoDTO> listarProcedimentosMaisRealizados()
            throws SQLException {

        List<ProcedimentoMaisRealizadoDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    p.codigo AS codigo_procedimento,
                    p.nome AS procedimento,
                    COUNT(pr.codigo) AS total_registros,
                    SUM(pr.quantidade) AS quantidade_realizada,
                    SUM(pr.quantidade * pr.valor_unitario) AS valor_total
                FROM procedimento p
                INNER JOIN procedimento_realizado pr
                    ON p.codigo = pr.codigo_procedimento
                GROUP BY p.codigo, p.nome
                ORDER BY quantidade_realizada DESC, p.nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new ProcedimentoMaisRealizadoDTO(
                        rs.getInt("codigo_procedimento"),
                        rs.getString("procedimento"),
                        rs.getInt("total_registros"),
                        rs.getInt("quantidade_realizada"),
                        rs.getBigDecimal("valor_total")
                ));
            }
        }

        return resultados;
    }

    public List<AnimaisPorEspecieDTO> listarAnimaisPorEspecie()
            throws SQLException {

        List<AnimaisPorEspecieDTO> resultados = new ArrayList<>();

        String sql = """
                SELECT
                    e.nome AS especie,
                    COUNT(a.codigo) AS quantidade
                FROM especie e
                LEFT JOIN animal a
                    ON a.codigo_especie = e.codigo
                GROUP BY e.codigo, e.nome
                ORDER BY quantidade DESC, e.nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultados.add(new AnimaisPorEspecieDTO(
                        rs.getString("especie"),
                        rs.getInt("quantidade")
                ));
            }
        }

        return resultados;
    }
}