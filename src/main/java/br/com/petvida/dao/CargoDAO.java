package br.com.petvida.dao;

import br.com.petvida.dto.CargoDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CargoDAO {

    private CargoDTO criarDTO(ResultSet rs)
            throws SQLException {

        return new CargoDTO(
                rs.getInt("codigo"),
                rs.getString("nome"),
                rs.getString("descricao")
        );
    }

    // listar todos os cargos
    public List<CargoDTO> listarCargos()
            throws SQLException {

        List<CargoDTO> cargos = new ArrayList<>();

        String sql = """
                SELECT codigo, nome, descricao
                FROM cargo
                ORDER BY nome
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                cargos.add(criarDTO(rs));
            }
        }

        return cargos;
    }

    // buscar cargo pelo codigo
    public CargoDTO buscarPorCodigo(int codigo)
            throws SQLException {

        String sql = """
                SELECT codigo, nome, descricao
                FROM cargo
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
}