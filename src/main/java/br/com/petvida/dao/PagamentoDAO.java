package br.com.petvida.dao;

import br.com.petvida.dto.PagamentoDTO;
import br.com.petvida.util.ConexaoMySQL;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO {

    private PagamentoDTO mapear(ResultSet rs) throws SQLException {
        Date data = rs.getDate("data_pagamento");
        return new PagamentoDTO(
                rs.getInt("codigo"),
                data == null ? null : data.toLocalDate(),
                rs.getBigDecimal("valor"),
                rs.getString("forma_pagamento"),
                rs.getInt("codigo_consulta")
        );
    }

    public List<PagamentoDTO> listarPagamentos() throws SQLException {
        List<PagamentoDTO> pagamentos = new ArrayList<>();
        String sql = """
                SELECT codigo, data_pagamento, valor, forma_pagamento, codigo_consulta
                FROM pagamento
                ORDER BY data_pagamento DESC, codigo DESC
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) pagamentos.add(mapear(rs));
        }
        return pagamentos;
    }

    public PagamentoDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = """
                SELECT codigo, data_pagamento, valor, forma_pagamento, codigo_consulta
                FROM pagamento WHERE codigo = ?
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    // a estrutura permite somente um pagamento por consulta
    public PagamentoDTO buscarPorConsulta(int codigoConsulta) throws SQLException {
        String sql = """
                SELECT codigo, data_pagamento, valor, forma_pagamento, codigo_consulta
                FROM pagamento WHERE codigo_consulta = ?
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, codigoConsulta);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void cadastrarPagamento(PagamentoDTO p) throws SQLException {
        String sql = """
                INSERT INTO pagamento
                (codigo, data_pagamento, valor, forma_pagamento, codigo_consulta)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, p.getCodigo());
            stmt.setDate(2, Date.valueOf(p.getDataPagamento()));
            stmt.setBigDecimal(3, p.getValor());
            stmt.setString(4, p.getFormaPagamento());
            stmt.setInt(5, p.getCodigoConsulta());
            stmt.executeUpdate();
        }
    }

    public boolean atualizarPagamento(PagamentoDTO p) throws SQLException {
        String sql = """
                UPDATE pagamento
                SET data_pagamento = ?, valor = ?, forma_pagamento = ?, codigo_consulta = ?
                WHERE codigo = ?
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(p.getDataPagamento()));
            stmt.setBigDecimal(2, p.getValor());
            stmt.setString(3, p.getFormaPagamento());
            stmt.setInt(4, p.getCodigoConsulta());
            stmt.setInt(5, p.getCodigo());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluirPagamento(int codigo) throws SQLException {
        String sql = "DELETE FROM pagamento WHERE codigo = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate() > 0;
        }
    }

    public BigDecimal calcularTotalAtendimento(int codigoConsulta) throws SQLException {
        String sql = """
                SELECT c.valor + COALESCE((
                    SELECT SUM(pr.quantidade * pr.valor_unitario)
                    FROM procedimento_realizado pr
                    WHERE pr.codigo_consulta = c.codigo
                ), 0) AS total
                FROM consulta c
                WHERE c.codigo = ?
                """;
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, codigoConsulta);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getBigDecimal("total") : null;
            }
        }
    }
}