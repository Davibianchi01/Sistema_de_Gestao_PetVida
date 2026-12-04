package br.com.petvida.dao;

import br.com.petvida.dto.EspecieDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EspecieDAO {

    private EspecieDTO criarDTO(ResultSet rs) throws SQLException {
        return new EspecieDTO(rs.getInt("codigo"), rs.getString("nome"));
    }

    public List<EspecieDTO> listarEspecies() throws SQLException {
        List<EspecieDTO> especies = new ArrayList<>();
        String sql = "SELECT codigo, nome FROM especie ORDER BY nome";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                especies.add(criarDTO(rs));
            }
        }
        return especies;
    }

    public EspecieDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = "SELECT codigo, nome FROM especie WHERE codigo = ?";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? criarDTO(rs) : null;
            }
        }
    }
}