package br.com.petvida.dao;

import br.com.petvida.dto.ProcedimentoDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProcedimentoDAO {

    private ProcedimentoDTO converter(ResultSet rs) throws SQLException {
        return new ProcedimentoDTO(
                rs.getInt("codigo"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getBigDecimal("valor_padrao")
        );
    }

    public List<ProcedimentoDTO> listarProcedimentos() throws SQLException {
        List<ProcedimentoDTO> resultado = new ArrayList<>();
        String sql = "SELECT codigo, nome, descricao, valor_padrao FROM procedimento ORDER BY nome";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                resultado.add(converter(rs));
            }
        }
        return resultado;
    }

    public ProcedimentoDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = "SELECT codigo, nome, descricao, valor_padrao FROM procedimento WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return converter(rs);
            }
        }
        return null;
    }

    public int cadastrarProcedimento(ProcedimentoDTO p) throws SQLException {
        String sql = "INSERT INTO procedimento (nome, descricao, valor_padrao) VALUES (?, ?, ?)";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setBigDecimal(3, p.getValorPadrao());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        throw new SQLException("Nao foi possivel recuperar o codigo do procedimento.");
    }

    public boolean atualizarProcedimento(ProcedimentoDTO p) throws SQLException {
        String sql = "UPDATE procedimento SET nome = ?, descricao = ?, valor_padrao = ? WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setBigDecimal(3, p.getValorPadrao());
            stmt.setInt(4, p.getCodigo());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluirProcedimento(int codigo) throws SQLException {
        String sql = "DELETE FROM procedimento WHERE codigo = ?";
        try (Connection c = ConexaoMySQL.conectar();
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate() > 0;
        }
    }
}