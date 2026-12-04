package br.com.petvida.dao;

import br.com.petvida.dto.SetorDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SetorDAO {

    // listar todos os setores
    public List<SetorDTO> listarSetores() throws SQLException {

        List<SetorDTO> setores = new ArrayList<>();

        String sql = """
                SELECT codigo, nome
                FROM setor
                ORDER BY codigo
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                SetorDTO setor = new SetorDTO(
                        rs.getInt("codigo"),
                        rs.getString("nome")
                );

                setores.add(setor);
            }
        }

        return setores;
    }

    // buscar setor por codigo
    public SetorDTO buscarPorCodigo(int codigo)
            throws SQLException {

        String sql = """
                SELECT codigo, nome
                FROM setor
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return new SetorDTO(
                            rs.getInt("codigo"),
                            rs.getString("nome")
                    );
                }
            }
        }

        return null;
    }

    // cadastrar novo setor
    public void cadastrarSetor(SetorDTO setor)
            throws SQLException {

        String sql = """
                INSERT INTO setor (codigo, nome)
                VALUES (?, ?)
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, setor.getCodigo());
            stmt.setString(2, setor.getNome());

            stmt.executeUpdate();
        }
    }

    // atualizar dados do setor
    public boolean atualizarSetor(SetorDTO setor)
            throws SQLException {

        String sql = """
                UPDATE setor
                SET nome = ?
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, setor.getNome());
            stmt.setInt(2, setor.getCodigo());

            return stmt.executeUpdate() > 0;
        }
    }

    // excluir setor por codigo
    public boolean excluirSetor(int codigo)
            throws SQLException {

        String sql = """
                DELETE FROM setor
                WHERE codigo = ?
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            return stmt.executeUpdate() > 0;
        }
    }
}