package br.com.petvida.testes;

import br.com.petvida.util.ConexaoMySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public final class AuditoriaPetVida {

    private AuditoriaPetVida() {
    }

    public static void main(String[] args) throws SQLException {
        try (Connection conexao = ConexaoMySQL.conectar()) {
            System.out.println("=== PETVIDA | AUDITORIA DO BANCO (SOMENTE LEITURA) ===");
            System.out.println("Banco selecionado: " + conexao.getCatalog());

            String[] tabelas = {
                    "cliente", "animal", "especie", "raca", "funcionario",
                    "cargo", "setor", "consulta", "vacina", "animal_vacina",
                    "procedimento", "procedimento_realizado", "pagamento"
            };
            System.out.println("\n1. TABELAS E QUANTIDADES");
            for (String tabela : tabelas) {
                if (!existeTabela(conexao, tabela)) {
                    System.out.println("[ATENCAO] Tabela ausente: " + tabela);
                    continue;
                }
                System.out.printf("%-25s %d registro(s)%n", tabela,
                        contar(conexao, "SELECT COUNT(*) FROM `" + tabela + "`"));
            }

            Map<String, String> verificacoes = new LinkedHashMap<>();
            verificacoes.put("Funcionarios sem cargo associado",
                    "SELECT COUNT(*) FROM funcionario WHERE codigo_cargo IS NULL");
            verificacoes.put("Funcionarios sem setor",
                    "SELECT COUNT(*) FROM funcionario WHERE codigo_setor IS NULL");
            verificacoes.put("Animais sem especie ou raca",
                    "SELECT COUNT(*) FROM animal WHERE codigo_especie IS NULL OR codigo_raca IS NULL");
            verificacoes.put("Raca nao pertence a especie do animal",
                    "SELECT COUNT(*) FROM animal a JOIN raca r ON r.codigo = a.codigo_raca "
                    + "WHERE a.codigo_especie <> r.codigo_especie");
            verificacoes.put("Funcionarios sem nome preenchido",
                    "SELECT COUNT(*) FROM funcionario WHERE nome IS NULL OR TRIM(nome) = ''");
            verificacoes.put("Funcionarios com endereco vazio (campo opcional)",
                    "SELECT COUNT(*) FROM funcionario WHERE endereco IS NULL OR TRIM(endereco) = ''");

            System.out.println("\n2. INTEGRIDADE E PREENCHIMENTO");
            for (Map.Entry<String, String> item : verificacoes.entrySet()) {
                try {
                    long quantidade = contar(conexao, item.getValue());
                    System.out.println((quantidade == 0 ? "[OK] " : "[VERIFICAR] ")
                            + item.getKey() + ": " + quantidade);
                } catch (SQLException e) {
                    System.out.println("[INDETERMINADO] " + item.getKey()
                            + ": " + e.getMessage());
                }
            }

            System.out.println("\n3. ENDERECOS DE FUNCIONARIOS");
            if (existeTabela(conexao, "funcionario")) {
                String sql = "SELECT codigo, nome, endereco FROM funcionario ORDER BY codigo";
                try (PreparedStatement stmt = conexao.prepareStatement(sql);
                     ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        String endereco = rs.getString("endereco");
                        System.out.printf("#%d - %s | %s%n",
                                rs.getInt("codigo"), rs.getString("nome"),
                                endereco == null || endereco.isBlank() ? "(nao informado)" : endereco);
                    }
                }
            }
            System.out.println("\nAuditoria concluida: nenhuma modificacao foi feita no MySQL.");
        }
    }

    private static boolean existeTabela(Connection conexao, String tabela) throws SQLException {
        String sql = "SELECT COUNT(*) FROM information_schema.tables "
                + "WHERE table_schema = DATABASE() AND table_name = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, tabela);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    private static long contar(Connection conexao, String sql) throws SQLException {
        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (!rs.next()) {
                throw new SQLException("A consulta nao retornou uma contagem.");
            }
            return rs.getLong(1);
        }
    }
}