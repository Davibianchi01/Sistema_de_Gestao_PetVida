package br.com.petvida.testes;

import br.com.petvida.bo.RelatorioBO;
import br.com.petvida.dto.ProcedimentoMaisRealizadoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TesteProcedimentosMaisRealizados {

    public static void main(String[] args) {

        RelatorioBO relatorioBO = new RelatorioBO();

        NumberFormat moeda = NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("pt-BR")
        );

        try {

            List<ProcedimentoMaisRealizadoDTO> relatorios =
                    relatorioBO.listarProcedimentosMaisRealizados();

            System.out.println(
                    "=== PROCEDIMENTOS MAIS REALIZADOS ===");

            int totalRegistros = 0;
            int quantidadeGeral = 0;
            BigDecimal valorGeral = BigDecimal.ZERO;

            for (ProcedimentoMaisRealizadoDTO relatorio : relatorios) {

                totalRegistros += relatorio.getTotalRegistros();

                quantidadeGeral += relatorio.getQuantidadeRealizada();

                valorGeral = valorGeral.add(
                        relatorio.getValorTotal()
                );
            }

            int limite = Math.min(10, relatorios.size());

            for (int i = 0; i < limite; i++) {

                ProcedimentoMaisRealizadoDTO relatorio =
                        relatorios.get(i);

                System.out.println(
                        (i + 1) + " - "
                                + relatorio.getNomeProcedimento()
                                + " | Codigo: "
                                + relatorio.getCodigoProcedimento()
                                + " | Registros: "
                                + relatorio.getTotalRegistros()
                                + " | Quantidade: "
                                + relatorio.getQuantidadeRealizada()
                                + " | Valor: "
                                + moeda.format(relatorio.getValorTotal())
                );
            }

            System.out.println("\n=== RESUMO ===");

            System.out.println(
                    "Tipos de procedimentos: " + relatorios.size());

            System.out.println(
                    "Total de registros: " + totalRegistros);

            System.out.println(
                    "Quantidade realizada: " + quantidadeGeral);

            System.out.println(
                    "Valor total dos procedimentos: "
                            + moeda.format(valorGeral));

            if (!relatorios.isEmpty()) {

                ProcedimentoMaisRealizadoDTO primeiro =
                        relatorios.get(0);

                System.out.println(
                        "Procedimento mais realizado: "
                                + primeiro.getNomeProcedimento()
                );
            }

            System.out.println("\nTeste concluido!");

        } catch (SQLException | IllegalStateException e) {

            System.out.println(
                    "Erro ao gerar relatorio: " + e.getMessage());
        }
    }
}