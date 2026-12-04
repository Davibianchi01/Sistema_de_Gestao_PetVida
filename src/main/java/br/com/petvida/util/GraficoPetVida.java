package br.com.petvida.util;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

// Gráficos do PetVida a partir dos resultados dos relatórios (sem acesso ao banco).
// Compatível com JFreeChart 1.5.x

public final class GraficoPetVida {

    private static final Color AZUL = new Color(23, 42, 62);
    private static final Color VERDE = new Color(15, 145, 133);
    private static final Color CINZA = new Color(219, 229, 236);
    private static final Color[] PALETA = {
            VERDE, AZUL, new Color(61, 132, 194),
            new Color(240, 164, 77), new Color(140, 98, 174),
            new Color(82, 169, 116), new Color(212, 105, 104)
    };
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private GraficoPetVida() { }

    // 1. Gráfico de pizza com os totais por espécie
    public static ChartPanel criarGraficoAnimaisPorEspecie(Map<String, Integer> dados) {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        dados.forEach((especie, quantidade) -> {
            if (especie != null && quantidade != null && quantidade > 0) {
                dataset.setValue(especie, quantidade);
            }
        });
        if (dataset.getItemCount() == 0) {
            throw new IllegalArgumentException("Não há animais para representar no gráfico.");
        }

        JFreeChart grafico = ChartFactory.createPieChart(
                "Distribuição de Animais por Espécie", dataset, true, true, false);
        PiePlot<String> plot = (PiePlot<String>) grafico.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);
        plot.setShadowPaint(null);

        // espaco entre o circulo e os rotulos, sem cortar as legendas

        plot.setInteriorGap(0.14);
        plot.setLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.setLabelBackgroundPaint(Color.WHITE);
        plot.setLabelOutlinePaint(null);
        plot.setLabelShadowPaint(null);
        NumberFormat formatoPercentual = NumberFormat.getPercentInstance(PT_BR);
        formatoPercentual.setMinimumFractionDigits(1);
        formatoPercentual.setMaximumFractionDigits(1);
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator(
                "{0}: {1} ({2})",
                NumberFormat.getIntegerInstance(PT_BR),
                formatoPercentual));
        for (int indice = 0; indice < dataset.getItemCount(); indice++) {
            plot.setSectionPaint(dataset.getKey(indice), PALETA[indice % PALETA.length]);
        }
        return criarPainel(grafico);
    }

    // 2. Gráfico de barras horizontais: quantidade de consultas por veterinário.
    public static ChartPanel criarGraficoConsultasPorVeterinario(Map<String, Integer> dados) {
        return criarBarras(
                "Consultas por Veterinário", "Consultas registradas", "Consultas", dados);
    }

    // 3. Gráfico de barras horizontais: quantidade de procedimentos realizados.
    public static ChartPanel criarGraficoProcedimentosMaisRealizados(Map<String, Integer> dados) {
        return criarBarras(
                "Procedimentos Mais Realizados", "Quantidade realizada", "Procedimentos", dados);
    }

    // 4. Gráfico de linha: faturamento realmente recebido, agrupado por mês.
    public static ChartPanel criarGraficoFaturamentoMensal(Map<String, ? extends Number> dados) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dados.forEach((mes, valor) -> {
            if (mes != null && valor != null) {
                dataset.addValue(valor.doubleValue(), "Faturamento (R$)", mes);
            }
        });
        if (dataset.getColumnCount() == 0) {
            throw new IllegalArgumentException("Não há valores de faturamento para exibir.");
        }

        JFreeChart grafico = ChartFactory.createLineChart(
                "Evolução do Faturamento Mensal", "Mês", "Faturamento recebido (R$)",
                dataset, PlotOrientation.VERTICAL, false, true, false);
        CategoryPlot plot = grafico.getCategoryPlot();
        configurarPlot(plot);
        LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, VERDE);
        renderer.setSeriesStroke(0, new BasicStroke(3.2f));
        renderer.setDefaultShapesVisible(true);
        plot.getDomainAxis().setCategoryLabelPositions(CategoryLabelPositions.UP_45);
        ((NumberAxis) plot.getRangeAxis()).setNumberFormatOverride(
                NumberFormat.getCurrencyInstance(PT_BR));
        return criarPainel(grafico);
    }

    // 5. Gráfico de barras: ranking dos animais que receberam mais consultas.
    public static ChartPanel criarGraficoAnimaisMaisAtendidos(Map<String, Integer> dados) {
        return criarBarras(
                "Animais Mais Atendidos", "Total de consultas", "Consultas", dados);
    }

    // 6. Gráfico de pizza: distribuição dos pagamentos por modalidade.
    public static ChartPanel criarGraficoFormasPagamento(Map<String, Integer> dados) {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        dados.forEach((forma, quantidade) -> {
            if (forma != null && quantidade != null && quantidade > 0) {
                dataset.setValue(forma, quantidade);
            }
        });
        if (dataset.getItemCount() == 0) {
            throw new IllegalArgumentException("Não há pagamentos para exibir no gráfico.");
        }

        JFreeChart grafico = ChartFactory.createPieChart(
                "Formas de Pagamento", dataset, true, true, false);
        PiePlot<String> plot = (PiePlot<String>) grafico.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);
        plot.setShadowPaint(null);

        // Espaco entre o circulo e os rotulos, sem cortar as legendas.
        plot.setInteriorGap(0.14);
        plot.setLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.setLabelBackgroundPaint(Color.WHITE);
        plot.setLabelOutlinePaint(null);
        plot.setLabelShadowPaint(null);
        NumberFormat percentual = NumberFormat.getPercentInstance(PT_BR);
        percentual.setMinimumFractionDigits(1);
        percentual.setMaximumFractionDigits(1);
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator(
                "{0}: {1} ({2})", NumberFormat.getIntegerInstance(PT_BR), percentual));
        for (int indice = 0; indice < dataset.getItemCount(); indice++) {
            plot.setSectionPaint(dataset.getKey(indice), PALETA[indice % PALETA.length]);
        }
        return criarPainel(grafico);
    }

    private static ChartPanel criarBarras(String titulo, String eixoNumerico,
                                          String legenda, Map<String, Integer> dados) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dados.forEach((nome, quantidade) -> {
            if (nome != null && quantidade != null && quantidade >= 0) {
                dataset.addValue(quantidade, legenda, nome);
            }
        });
        if (dataset.getColumnCount() == 0) {
            throw new IllegalArgumentException("Não há dados disponíveis para o gráfico.");
        }

        JFreeChart grafico = ChartFactory.createBarChart(
                titulo, "", eixoNumerico, dataset,
                PlotOrientation.HORIZONTAL, false, true, false);
        CategoryPlot plot = grafico.getCategoryPlot();
        configurarPlot(plot);
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, VERDE);
        renderer.setMaximumBarWidth(0.14);
        renderer.setDefaultItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setDefaultItemLabelsVisible(true);
        ((NumberAxis) plot.getRangeAxis()).setStandardTickUnits(
                NumberAxis.createIntegerTickUnits());
        return criarPainel(grafico);
    }

    private static void configurarPlot(CategoryPlot plot) {
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);
        plot.setRangeGridlinePaint(CINZA);
        plot.setDomainGridlinesVisible(false);
        plot.getDomainAxis().setLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.getDomainAxis().setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.getRangeAxis().setLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.getRangeAxis().setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 11));
    }

    private static ChartPanel criarPainel(JFreeChart grafico) {
        grafico.setBackgroundPaint(Color.WHITE);
        if (grafico.getTitle() != null) {
            grafico.getTitle().setFont(new Font("Segoe UI", Font.BOLD, 18));
            grafico.getTitle().setPaint(AZUL);
        }
        ChartPanel painel = new ChartPanel(grafico);
        painel.setPreferredSize(new java.awt.Dimension(850, 370));
        painel.setMinimumSize(new java.awt.Dimension(310, 270));
        painel.setBackground(Color.WHITE);
        painel.setMouseWheelEnabled(true);
        return painel;
    }
}