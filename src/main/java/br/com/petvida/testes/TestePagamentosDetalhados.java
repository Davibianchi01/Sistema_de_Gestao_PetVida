package br.com.petvida.testes;

import br.com.petvida.bo.RelatorioBO;
import br.com.petvida.dto.PagamentoDetalhadoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TestePagamentosDetalhados {

    public static void main(String[] args) {

        RelatorioBO relatorioBO = new RelatorioBO();

        NumberFormat moeda = NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("pt-BR")
        );

        try {

            List<PagamentoDetalhadoDTO> pagamentos =
                    relatorioBO.listarPagamentosDetalhados();

            System.out.println(
                    "=== RELATORIO DETALHADO DE PAGAMENTOS ===");

            BigDecimal totalGeral = BigDecimal.ZERO;

            for (PagamentoDetalhadoDTO pagamento : pagamentos) {
                totalGeral = totalGeral.add(pagamento.getValor());
            }

            int limite = Math.min(10, pagamentos.size());

            for (int i = 0; i < limite; i++) {

                PagamentoDetalhadoDTO pagamento = pagamentos.get(i);

                System.out.println(
                        "\nPagamento: " + pagamento.getCodigoPagamento()
                                + "\nData: " + pagamento.getDataPagamento()
                                + "\nAnimal: " + pagamento.getNomeAnimal()
                                + "\nVeterinario: " + pagamento.getNomeVeterinario()
                                + "\nConsulta: " + pagamento.getCodigoConsulta()
                                + "\nValor: " + moeda.format(pagamento.getValor())
                                + "\nForma: " + pagamento.getFormaPagamento()
                );
            }

            System.out.println("\n=== RESUMO ===");

            System.out.println(
                    "Pagamentos listados: " + limite);

            System.out.println(
                    "Total de registros: " + pagamentos.size());

            System.out.println(
                    "Total recebido: " + moeda.format(totalGeral));

            System.out.println("\nTeste concluido!");

        } catch (SQLException | IllegalStateException e) {

            System.out.println(
                    "Erro ao gerar relatorio: " + e.getMessage());
        }
    }
}