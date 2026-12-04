package br.com.petvida.dao;

import br.com.petvida.dto.VacinaDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VacinaDAO {

    private VacinaDTO montarDTO(ResultSet rs) throws SQLException {
        return new VacinaDTO(
                rs.getInt("codigo"), rs.getString("nome"),
                rs.getString("fabricante"), rs.getBigDecimal("valor")
        );
    }

    public List<VacinaDTO> listarVacinas() throws SQLException {
        String sql = "SELECT codigo, nome, fabricante, valor FROM vacina ORDER BY nome";
        List<VacinaDTO> resultado = new ArrayList<>();
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) resultado.add(montarDTO(rs));
        }
        return resultado;
    }

    public VacinaDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = "SELECT codigo, nome, fabricante, valor FROM vacina WHERE codigo = ?";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? montarDTO(rs) : null;
            }
        }
    }

    // o campo codigo da tabela vacina NAO e AUTO_INCREMENT.
    public void cadastrarVacina(VacinaDTO vacina) throws SQLException {
        String sql = "INSERT INTO vacina (codigo, nome, fabricante, valor) VALUES (?, ?, ?, ?)";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, vacina.getCodigo());
            stmt.setString(2, vacina.getNome());
            stmt.setString(3, vacina.getFabricante());
            stmt.setBigDecimal(4, vacina.getValor());
            stmt.executeUpdate();
        }
    }

    public boolean atualizarVacina(VacinaDTO vacina) throws SQLException {
        String sql = "UPDATE vacina SET nome = ?, fabricante = ?, valor = ? WHERE codigo = ?";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, vacina.getNome());
            stmt.setString(2, vacina.getFabricante());
            stmt.setBigDecimal(3, vacina.getValor());
            stmt.setInt(4, vacina.getCodigo());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluirVacina(int codigo) throws SQLException {
        String sql = "DELETE FROM vacina WHERE codigo = ?";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate() > 0;
        }
    }
}