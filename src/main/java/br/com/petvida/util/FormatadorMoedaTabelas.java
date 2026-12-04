package br.com.petvida.util;

import javax.swing.AbstractButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import java.awt.Component;
import java.awt.Container;
import java.math.BigDecimal;
import java.text.Normalizer;
import java.text.NumberFormat;
import java.util.Locale;

// Aplica o formato brasileiro (R$ 1.234,56) a colunas monetarias de JTables.
//
// Nao altera o TableModel ou os valores reais (BigDecimal, Number, String).
// Nao interfere em selecao, edicao, listeners, DAO, BO ou MySQL.
// Funciona tambem com tabelas dentro de abas e JScrollPanes.
//Preserva o renderizador anterior, inclusive as cores de selecao.


public final class FormatadorMoedaTabelas {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private FormatadorMoedaTabelas() { }

    public static void aplicar(Component componente) {
        if (componente == null) {
            return;
        }

        if (componente instanceof JTable tabela) {
            aplicarNaTabela(tabela);
        }

        if (componente instanceof Container container) {
            for (Component filho : container.getComponents()) {
                aplicar(filho);
            }
        }
    }

    // permite usar o recurso diretamente em uma JTable, se desejado
    public static void aplicarNaTabela(JTable tabela) {
        if (tabela == null) {
            return;
        }

        for (int indice = 0; indice < tabela.getColumnCount(); indice++) {
            TableColumn coluna = tabela.getColumnModel().getColumn(indice);
            String cabecalho = String.valueOf(coluna.getHeaderValue());

            if (!ehColunaMonetaria(cabecalho)) {
                continue;
            }

            TableCellRenderer original = coluna.getCellRenderer();
            if (original instanceof RenderizadorMoeda) {
                continue;
            }
            if (original == null) {
                original = tabela.getDefaultRenderer(tabela.getColumnClass(indice));
            }

            coluna.setCellRenderer(new RenderizadorMoeda(original));
        }
    }

    private static boolean ehColunaMonetaria(String cabecalho) {
        String nome = Normalizer.normalize(cabecalho, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();

        return nome.contains("r$")
                || nome.startsWith("valor")
                || nome.startsWith("salario")
                || nome.startsWith("preco")
                || nome.startsWith("custo")
                || nome.startsWith("subtotal")
                || nome.startsWith("faturamento")
                || nome.startsWith("receita")
                || nome.startsWith("lucro")
                || nome.equals("total pago")
                || nome.equals("total do atendimento");
    }

    private static String formatar(Object valor) {
        if (valor == null) {
            return "";
        }

        if (valor instanceof Number numero) {
            return NumberFormat.getCurrencyInstance(PT_BR).format(numero);
        }

        String texto = valor.toString().trim();
        if (texto.isEmpty()) {
            return "";
        }
        if (texto.contains("R$") || texto.contains("r$")) {
            return texto; // Evita colocar R$ duas vezes.
        }

        try {
            String numero = texto.replace(" ", "").replace("\u00a0", "");
            int ultimaVirgula = numero.lastIndexOf(',');
            int ultimoPonto = numero.lastIndexOf('.');

            if (ultimaVirgula >= 0 && ultimoPonto >= 0) {
                if (ultimaVirgula > ultimoPonto) {
                    numero = numero.replace(".", "").replace(',', '.');
                } else {
                    numero = numero.replace(",", "");
                }
            } else if (ultimaVirgula >= 0) {
                numero = numero.replace(',', '.');
            }

            if (!numero.matches("[+-]?\\d+(\\.\\d+)?")) {
                return texto;
            }
            return NumberFormat.getCurrencyInstance(PT_BR)
                    .format(new BigDecimal(numero));
        } catch (NumberFormatException erro) {
            return texto;
        }
    }

    private static final class RenderizadorMoeda implements TableCellRenderer {
        private final TableCellRenderer delegado;

        private RenderizadorMoeda(TableCellRenderer delegado) {
            this.delegado = delegado;
        }

        @Override
        public Component getTableCellRendererComponent(
                JTable tabela, Object valor, boolean selecionado,
                boolean foco, int linha, int coluna) {

            Component visual = delegado.getTableCellRendererComponent(
                    tabela, valor, selecionado, foco, linha, coluna);
            String texto = formatar(valor);

            if (visual instanceof JLabel label) {
                label.setText(texto);
                label.setHorizontalAlignment(SwingConstants.CENTER);
            } else if (visual instanceof JTextField campo) {
                campo.setText(texto);
                campo.setHorizontalAlignment(JTextField.CENTER);
            } else if (visual instanceof AbstractButton botao) {
                botao.setText(texto);
                botao.setHorizontalAlignment(SwingConstants.CENTER);
            }
            return visual;
        }
    }
}