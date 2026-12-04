package br.com.petvida.dao;

import br.com.petvida.dto.AplicacaoVacinaDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AplicacaoVacinaDAO {

    private AplicacaoVacinaDTO montarDTO(ResultSet rs) throws SQLException {
        Date data = rs.getDate("data_aplicacao");

        return new AplicacaoVacinaDTO(
                rs.getInt("codigo_animal"),
                rs.getInt("codigo_vacina"),
                data != null ? data.toLocalDate() : null
        );
    }

    public List<AplicacaoVacinaDTO> listarAplicacoes() throws SQLException {
        String sql = """
                SELECT codigo_animal, codigo_vacina, data_aplicacao
                FROM animal_vacina
                ORDER BY data_aplicacao DESC, codigo_animal, codigo_vacina
                """;
        List<AplicacaoVacinaDTO> resultado = new ArrayList<>();
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) resultado.add(montarDTO(rs));
        }
        return resultado;
    }

    public List<AplicacaoVacinaDTO> listarPorAnimal(int codigoAnimal) throws SQLException {
        String sql = """
                SELECT codigo_animal, codigo_vacina, data_aplicacao
                FROM animal_vacina WHERE codigo_animal = ?
                ORDER BY data_aplicacao DESC, codigo_vacina
                """;
        List<AplicacaoVacinaDTO> resultado = new ArrayList<>();
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigoAnimal);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) resultado.add(montarDTO(rs));
            }
        }
        return resultado;
    }

    public AplicacaoVacinaDTO buscar(int codigoAnimal, int codigoVacina,
                                     LocalDate data) throws SQLException {
        String sql = """
                SELECT codigo_animal, codigo_vacina, data_aplicacao
                FROM animal_vacina
                WHERE codigo_animal = ? AND codigo_vacina = ? AND data_aplicacao = ?
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigoAnimal);
            stmt.setInt(2, codigoVacina);
            stmt.setDate(3, Date.valueOf(data));
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? montarDTO(rs) : null;
            }
        }
    }

    public void cadastrarAplicacao(AplicacaoVacinaDTO a) throws SQLException {
        String sql = """
                INSERT INTO animal_vacina (codigo_animal, codigo_vacina, data_aplicacao)
                VALUES (?, ?, ?)
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, a.getCodigoAnimal());
            stmt.setInt(2, a.getCodigoVacina());
            stmt.setDate(3, Date.valueOf(a.getDataAplicacao()));
            stmt.executeUpdate();
        }
    }

    // a chave primaria e composta: atualizar exige identificar a linha original.
    public boolean atualizarAplicacao(AplicacaoVacinaDTO original,
                                       AplicacaoVacinaDTO nova) throws SQLException {
        String sql = """
                UPDATE animal_vacina
                SET codigo_animal = ?, codigo_vacina = ?, data_aplicacao = ?
                WHERE codigo_animal = ? AND codigo_vacina = ? AND data_aplicacao = ?
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, nova.getCodigoAnimal());
            stmt.setInt(2, nova.getCodigoVacina());
            stmt.setDate(3, Date.valueOf(nova.getDataAplicacao()));
            stmt.setInt(4, original.getCodigoAnimal());
            stmt.setInt(5, original.getCodigoVacina());
            stmt.setDate(6, Date.valueOf(original.getDataAplicacao()));
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluirAplicacao(AplicacaoVacinaDTO a) throws SQLException {
        String sql = """
                DELETE FROM animal_vacina
                WHERE codigo_animal = ? AND codigo_vacina = ? AND data_aplicacao = ?
                """;
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, a.getCodigoAnimal());
            stmt.setInt(2, a.getCodigoVacina());
            stmt.setDate(3, Date.valueOf(a.getDataAplicacao()));
            return stmt.executeUpdate() > 0;
        }
    }
}