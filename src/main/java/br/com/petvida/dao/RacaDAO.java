package br.com.petvida.dao;

import br.com.petvida.dto.RacaDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RacaDAO {

    private RacaDTO criarDTO(ResultSet rs) throws SQLException {
        return new RacaDTO(rs.getInt("codigo"),
                           rs.getString("nome"),
                           rs.getInt("codigo_especie"));
    }

    // buscar somente as raças vinculadas à espécie selecionada
    public List<RacaDTO> listarRacasPorEspecie(int codigoEspecie) throws SQLException {
        List<RacaDTO> racas = new ArrayList<>();
        String sql = """
                SELECT codigo, nome, codigo_especie
                FROM raca
                WHERE codigo_especie = ?
                ORDER BY nome
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigoEspecie);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    racas.add(criarDTO(rs));
                }
            }
        }
        return racas;
    }

    public RacaDTO buscarPorCodigo(int codigo) throws SQLException {
        String sql = """
                SELECT codigo, nome, codigo_especie
                FROM raca
                WHERE codigo = ?
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? criarDTO(rs) : null;
            }
        }
    }
}