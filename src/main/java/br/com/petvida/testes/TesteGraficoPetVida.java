package br.com.petvida.testes;

import br.com.petvida.util.ConexaoMySQL;
import br.com.petvida.util.GraficoPetVida;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class TesteGraficoPetVida {

    public static void main(String[] args) {

        Map<String, Integer> dados = new LinkedHashMap<>();

        String sql = """
                SELECT
                    e.nome AS especie,
                    COUNT(a.codigo) AS quantidade
                FROM especie e
                LEFT JOIN animal a
                    ON a.codigo_especie = e.codigo
                GROUP BY e.codigo, e.nome
                ORDER BY quantidade DESC
                """;

        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                dados.put(
                        rs.getString("especie"),
                        rs.getInt("quantidade")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao consultar o banco: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Exibir o gráfico em uma janela Swing
        SwingUtilities.invokeLater(() -> {

            JFrame janela = new JFrame(
                    "PetVida - Gráfico de Animais por Espécie"
            );

            janela.setDefaultCloseOperation(
                    JFrame.DISPOSE_ON_CLOSE
            );

            janela.setContentPane(
                    GraficoPetVida.criarGraficoAnimaisPorEspecie(dados)
            );

            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}
