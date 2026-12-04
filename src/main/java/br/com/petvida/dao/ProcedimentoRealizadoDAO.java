package br.com.petvida.dao;

import br.com.petvida.dto.ProcedimentoRealizadoDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProcedimentoRealizadoDAO {

    private static final String COLUNAS = "codigo, codigo_consulta, codigo_procedimento, " +
            "quantidade, valor_unitario, observacao";

    private ProcedimentoRealizadoDTO converter(ResultSet rs) throws SQLException {
        return new ProcedimentoRealizadoDTO(
                rs.getInt("codigo"),
                rs.getInt("codigo_consulta"),
                rs.getInt("codigo_procedimento"),
                rs.getInt("quantidade"),
                rs.getBigDecimal("valor_unitario"),
                rs.getString("observacao")
        );
    }

    public List<ProcedimentoRealizadoDTO> listarRealizados() throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM procedimento_realizado ORDER BY codigo";
        List<ProcedimentoRealizadoDTO> resultado = new ArrayList<>();
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) resultado.add(converter(rs));
        }
        return resultado;
    }

    public List<ProcedimentoRealizadoDTO> listarPorConsulta(int codigoConsulta) throws SQLException {
        String sql = "SELECT " + COLUNAS +
                " FROM procedimento_realizado WHERE codigo_consulta = ? ORDER BY codigo";
        List<ProcedimentoRealizadoDTO> resultado = new ArrayList<>();
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, codigoConsulta);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) resultado.add(converter(rs));
            }
        }
        return resultado;
    }

    public ProcedimentoRealizadoDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM procedimento_realizado WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return converter(rs);
            }
        }
        return null;
    }

    public void cadastrarRealizado(ProcedimentoRealizadoDTO p) throws SQLException {
        String sql = "INSERT INTO procedimento_realizado " +
                "(codigo, codigo_consulta, codigo_procedimento, quantidade, valor_unitario, observacao) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, p.getCodigo());
            stmt.setInt(2, p.getCodigoConsulta());
            stmt.setInt(3, p.getCodigoProcedimento());
            stmt.setInt(4, p.getQuantidade());
            stmt.setBigDecimal(5, p.getValorUnitario());
            stmt.setString(6, p.getObservacao());
            stmt.executeUpdate();
        }
    }

    public boolean atualizarRealizado(ProcedimentoRealizadoDTO p) throws SQLException {
        String sql = "UPDATE procedimento_realizado SET codigo_consulta = ?, codigo_procedimento = ?, " +
                "quantidade = ?, valor_unitario = ?, observacao = ? WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, p.getCodigoConsulta());
            stmt.setInt(2, p.getCodigoProcedimento());
            stmt.setInt(3, p.getQuantidade());
            stmt.setBigDecimal(4, p.getValorUnitario());
            stmt.setString(5, p.getObservacao());
            stmt.setInt(6, p.getCodigo());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluirRealizado(int codigo) throws SQLException {
        String sql = "DELETE FROM procedimento_realizado WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate() > 0;
        }
    }
}