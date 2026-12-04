package br.com.petvida.testes;

import br.com.petvida.bo.RelatorioBO;
import br.com.petvida.dto.FaturamentoMensalDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TesteRelatorio {

    public static void main(String[] args) {

        RelatorioBO relatorioBO = new RelatorioBO();

        NumberFormat moeda = NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("pt-BR")
        );

        try {

            List<FaturamentoMensalDTO> relatorios =
                    relatorioBO.listarFaturamentoMensal();

            System.out.println(
                    "=== RELATORIO DE FATURAMENTO MENSAL ==="
            );

            for (FaturamentoMensalDTO relatorio : relatorios) {

                System.out.println(
                        "Mes: " + relatorio.getMes()
                                + " | Pagamentos: "
                                + relatorio.getQuantidadePagamentos()
                                + " | Faturamento: "
                                + moeda.format(relatorio.getFaturamento())
                );
            }

            BigDecimal total =
                    relatorioBO.calcularFaturamentoTotal(relatorios);

            System.out.println("\n=== RESUMO FINANCEIRO ===");

            System.out.println(
                    "Meses analisados: " + relatorios.size()
            );

            System.out.println(
                    "Faturamento total: " + moeda.format(total)
            );

            System.out.println("\nTeste concluido!");

        } catch (SQLException | IllegalStateException e) {

            System.out.println(
                    "Erro ao gerar relatorio: " + e.getMessage()
            );
        }
    }
}