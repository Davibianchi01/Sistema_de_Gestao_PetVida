package br.com.petvida.view;

import br.com.petvida.controller.RelatorioController;
import br.com.petvida.util.RelatorioPdfExporter;
import br.com.petvida.util.GraficoPetVida;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.ChartUtils;
import br.com.petvida.dto.*;
import javax.swing.filechooser.FileSystemView;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.File;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

/** Interface de relatórios do PetVida. Não modifica dados no banco. */
public class RelatorioView extends JFrame {

    private static final Color AZUL = new Color(23, 42, 62);
    private static final Color VERDE = new Color(15, 145, 133);
    private static final Color FUNDO = new Color(244, 247, 251);
    private static final Color TEXTO = new Color(32, 47, 64);
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private static final String[] TIPOS = {
            "Resumo geral",
            "Animais por espécie",
            "Animais mais atendidos",
            "Consultas por veterinário",
            "Consultas por período",
            "Procedimentos mais realizados",
            "Faturamento mensal",
            "Formas de pagamento",
            "Pagamentos detalhados",
            "Vacinação por animal"
    };

    private final RelatorioController controller = new RelatorioController();
    private final JComboBox<String> comboTipo = new JComboBox<>(TIPOS);
    private final JTextField campoInicio = new JTextField(10);
    private final JTextField campoFim = new JTextField(10);
    private final JTextField campoAnimal = new JTextField(7);
    private final JLabel legenda = new JLabel("Selecione um relatório e clique em Gerar relatório.");
    private final JLabel status = new JLabel("Pronto para consultar o banco MySQL.");
    private final JButton botaoGerar = new JButton("Gerar relatório");
    private final JButton botaoExportar = new JButton("Exportar CSV");
    private final JButton botaoPdf = new JButton("Exportar PDF");
    private final JButton botaoGrafico = new JButton("Ver gráfico");
    private final JButton botaoSalvarGrafico = new JButton("Salvar gráfico (PNG)");
    private final JTabbedPane abasResultados = new JTabbedPane();
    private final JPanel areaGrafico = new JPanel(new GridBagLayout());
    private ChartPanel graficoAtual;

    private final DefaultTableModel modelo = new DefaultTableModel() {
        @Override public boolean isCellEditable(int linha, int coluna) { return false; }
        @Override public Class<?> getColumnClass(int coluna) { return Object.class; }
    };
    private final JTable tabela = new JTable(modelo);
    private String ultimoTitulo = "Relatório";
    private String ultimoFiltro = "nenhum";
    private int ultimoTipo = 0;
    private boolean carregando;

    public RelatorioView() {
        setTitle("PetVida — Relatórios e Indicadores");
        setSize(1120, 720);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        construirTela();
        ajustarFiltros();
        comboTipo.addActionListener(e -> ajustarFiltros());
        botaoGerar.addActionListener(e -> gerar());
        botaoExportar.addActionListener(e -> exportarCsv());
        botaoPdf.addActionListener(e -> exportarPdf());
        botaoGrafico.addActionListener(e -> visualizarGrafico());
        botaoSalvarGrafico.addActionListener(e -> {
            if (graficoAtual != null) salvarGraficoPng(graficoAtual);
        });
        gerar();
    }

    private void construirTela() {
        JPanel raiz = new JPanel(new BorderLayout(0, 16));
        raiz.setBackground(FUNDO);
        setContentPane(raiz);

        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(AZUL);
        cabecalho.setBorder(new EmptyBorder(23, 28, 23, 28));
        JLabel titulo = new JLabel("RELATÓRIOS DA CLÍNICA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        JLabel subtitulo = new JLabel("Indicadores, consultas, vacinação e resultados financeiros");
        subtitulo.setForeground(new Color(177, 201, 214));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JPanel nomes = new JPanel(new GridLayout(2, 1, 0, 5));
        nomes.setOpaque(false);
        nomes.add(titulo);
        nomes.add(subtitulo);
        cabecalho.add(nomes, BorderLayout.WEST);
        raiz.add(cabecalho, BorderLayout.NORTH);

        JPanel corpo = new JPanel(new BorderLayout(0, 14));
        corpo.setBackground(FUNDO);
        corpo.setBorder(new EmptyBorder(4, 25, 6, 25));
        raiz.add(corpo, BorderLayout.CENTER);

        JPanel filtros = new JPanel(new GridBagLayout());
        filtros.setBackground(Color.WHITE);
        filtros.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(219, 229, 236)),
                new EmptyBorder(14, 15, 14, 15)));

        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0; g.insets = new Insets(0, 0, 7, 10);
        g.anchor = GridBagConstraints.WEST;
        g.gridx = 0; filtros.add(new JLabel("Tipo de relatório"), g);
        g.gridx = 1; filtros.add(new JLabel("Data inicial (AAAA-MM-DD)"), g);
        g.gridx = 2; filtros.add(new JLabel("Data final (AAAA-MM-DD)"), g);
        g.gridx = 3; filtros.add(new JLabel("Código do animal"), g);

        g.gridy = 1; g.weightx = 0; g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.weightx = 1; comboTipo.setPreferredSize(new Dimension(255, 35)); filtros.add(comboTipo, g);
        g.gridx = 1; g.weightx = 0; campoInicio.setPreferredSize(new Dimension(140, 35)); filtros.add(campoInicio, g);
        g.gridx = 2; campoFim.setPreferredSize(new Dimension(140, 35)); filtros.add(campoFim, g);
        g.gridx = 3; campoAnimal.setPreferredSize(new Dimension(100, 35)); filtros.add(campoAnimal, g);

        g.gridy = 2; g.gridx = 0; g.gridwidth = 4;
        g.insets = new Insets(14, 0, 0, 0);
        g.fill = GridBagConstraints.HORIZONTAL;
        JPanel comandos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        comandos.setOpaque(false);
        botaoGerar.setBackground(VERDE);
        botaoGerar.setForeground(Color.WHITE);
        botaoGerar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        botaoGerar.setPreferredSize(new Dimension(165, 37));
        botaoExportar.setPreferredSize(new Dimension(145, 37));
        botaoExportar.setEnabled(false);
        botaoPdf.setPreferredSize(new Dimension(155, 37));
        botaoPdf.setBackground(AZUL);
        botaoPdf.setForeground(Color.WHITE);
        botaoPdf.setEnabled(false);
        comandos.add(botaoGerar);
        comandos.add(botaoExportar);
        comandos.add(botaoPdf);
        botaoGrafico.setPreferredSize(new Dimension(145, 37));
        botaoGrafico.setEnabled(false);
        botaoGrafico.setToolTipText("Exibe o gráfico dentro do próprio módulo Relatórios.");
        comandos.add(botaoGrafico);
        filtros.add(comandos, g);
        corpo.add(filtros, BorderLayout.NORTH);

        JPanel resultados = new JPanel(new BorderLayout(0, 10));
        resultados.setBackground(Color.WHITE);
        resultados.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(219, 229, 236)),
                new EmptyBorder(15, 16, 12, 16)));
        legenda.setForeground(TEXTO);
        legenda.setFont(new Font("Segoe UI", Font.BOLD, 15));
        resultados.add(legenda, BorderLayout.NORTH);

        tabela.setRowHeight(29);
        tabela.setAutoCreateRowSorter(true);
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable t, Object value, boolean selected, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, focus, row, col);
                setBorder(new EmptyBorder(2, 9, 2, 9));
                if (value instanceof BigDecimal quantia) {
                    setText(NumberFormat.getCurrencyInstance(PT_BR).format(quantia));
                    setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    setHorizontalAlignment(value instanceof Number
                            ? SwingConstants.RIGHT : SwingConstants.LEFT);
                }
                return this;
            }
        });
        // Tabela e gráfico convivem no mesmo módulo, sem JDialog ou nova janela.
        abasResultados.setFont(new Font("Segoe UI", Font.BOLD, 13));
        abasResultados.setBackground(Color.WHITE);
        abasResultados.addTab("Tabela de dados", new JScrollPane(tabela));

        JPanel painelAbaGrafico = new JPanel(new BorderLayout(0, 8));
        painelAbaGrafico.setBackground(Color.WHITE);
        painelAbaGrafico.setBorder(new EmptyBorder(10, 4, 4, 4));

        JPanel barraGrafico = new JPanel(new BorderLayout());
        barraGrafico.setBackground(Color.WHITE);
        JLabel textoGrafico = new JLabel("Indicadores gerados a partir dos dados exibidos na tabela");
        textoGrafico.setForeground(new Color(95, 111, 125));
        textoGrafico.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        barraGrafico.add(textoGrafico, BorderLayout.WEST);
        botaoSalvarGrafico.setBackground(AZUL);
        botaoSalvarGrafico.setForeground(Color.WHITE);
        botaoSalvarGrafico.setEnabled(false);
        barraGrafico.add(botaoSalvarGrafico, BorderLayout.EAST);
        painelAbaGrafico.add(barraGrafico, BorderLayout.NORTH);

        areaGrafico.setBackground(Color.WHITE);
        areaGrafico.add(criarAvisoGrafico("Gere um relatório para visualizar os indicadores."));
        painelAbaGrafico.add(areaGrafico, BorderLayout.CENTER);
        abasResultados.addTab("Gráfico", painelAbaGrafico);
        abasResultados.setEnabledAt(1, false);

        resultados.add(abasResultados, BorderLayout.CENTER);
        corpo.add(resultados, BorderLayout.CENTER);

        status.setBorder(new EmptyBorder(0, 26, 13, 26));
        status.setForeground(new Color(95, 111, 125));
        raiz.add(status, BorderLayout.SOUTH);
    }

    private void ajustarFiltros() {
        int tipo = comboTipo.getSelectedIndex();
        boolean periodo = tipo == 4;
        boolean animal = tipo == 9;
        campoInicio.setEnabled(periodo);
        campoFim.setEnabled(periodo);
        campoAnimal.setEnabled(animal);
        campoInicio.setToolTipText(periodo ? "Informe a data inicial" : "Usado apenas no relatório por período");
        campoAnimal.setToolTipText(animal ? "Informe o código do animal" : "Usado apenas no histórico de vacinação");
        boolean corresponde = ultimoTipo == tipo && modelo.getRowCount() > 0;
        botaoExportar.setEnabled(!carregando && corresponde);
        botaoPdf.setEnabled(!carregando && corresponde);
        atualizarBotaoGrafico();
    }

    private void gerar() {
        if (carregando) return;
        int tipo = comboTipo.getSelectedIndex();
        final LocalDate inicio, fim;
        final int codigoAnimal;
        try {
            if (tipo == 4) {
                inicio = LocalDate.parse(campoInicio.getText().trim());
                fim = LocalDate.parse(campoFim.getText().trim());
                if (fim.isBefore(inicio)) {
                    mostrarErro("A data final não pode ser anterior à inicial.");
                    return;
                }
            } else {
                inicio = null; fim = null;
            }
            if (tipo == 9) {
                codigoAnimal = Integer.parseInt(campoAnimal.getText().trim());
                if (codigoAnimal <= 0) throw new NumberFormatException();
            } else {
                codigoAnimal = 0;
            }
        } catch (DateTimeParseException ex) {
            mostrarErro("Informe as datas no formato AAAA-MM-DD.");
            return;
        } catch (NumberFormatException ex) {
            mostrarErro("Informe um código de animal inteiro e positivo.");
            return;
        }

        carregando = true;
        botaoGerar.setEnabled(false);
        botaoExportar.setEnabled(false);
        botaoPdf.setEnabled(false);
        atualizarBotaoGrafico();
        status.setText("Consultando os dados...");
        SwingWorker<Resultado, Void> worker = new SwingWorker<>() {
            @Override protected Resultado doInBackground() throws Exception {
                return consultar(tipo, inicio, fim, codigoAnimal);
            }
            @Override protected void done() {
                carregando = false;
                botaoGerar.setEnabled(true);
                try {
                    Resultado resultado = get();
                    exibir(resultado);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    mostrarErro("Consulta interrompida.");
                } catch (ExecutionException ex) {
                    Throwable causa = ex.getCause();
                    String mensagem = causa == null ? ex.getMessage() : causa.getMessage();
                    mostrarErro("Não foi possível gerar o relatório: " + mensagem);
                    status.setText("Erro na consulta ao banco de dados.");
                }
            }
        };
        worker.execute();
    }

    private record Resultado(String titulo, String[] colunas, List<Object[]> linhas,
                             String filtros, int tipo) { }

    private Resultado consultar(int tipo, LocalDate inicio, LocalDate fim, int codigoAnimal)
            throws SQLException {
        List<Object[]> linhas = new ArrayList<>();
        String[] colunas;
        switch (tipo) {
            case 0 -> {
                var r = controller.resumoGeral();
                colunas = new String[]{"Indicador", "Valor"};
                linhas.add(new Object[]{"Animais cadastrados", r.animais()});
                linhas.add(new Object[]{"Consultas registradas", r.consultas()});
                linhas.add(new Object[]{"Pagamentos registrados", r.pagamentos()});
                linhas.add(new Object[]{"Faturamento recebido", r.totalRecebido()});
            }
            case 1 -> {
                colunas = new String[]{"Espécie", "Quantidade"};
                for (var r : controller.animaisPorEspecie())
                    linhas.add(new Object[]{r.getEspecie(), r.getQuantidade()});
            }
            case 2 -> {
                colunas = new String[]{"Código do animal", "Nome", "Espécie", "Consultas"};
                for (var r : controller.animaisMaisAtendidos())
                    linhas.add(new Object[]{r.getCodigoAnimal(), r.getNomeAnimal(), r.getEspecie(), r.getTotalConsultas()});
            }
            case 3 -> {
                colunas = new String[]{"Código do veterinário", "Veterinário", "Consultas"};
                for (var r : controller.consultasPorVeterinario())
                    linhas.add(new Object[]{r.getCodigoVeterinario(), r.getNomeVeterinario(), r.getTotalConsultas()});
            }
            case 4 -> {
                colunas = new String[]{"Mês", "Consultas", "Valor das consultas"};
                for (var r : controller.consultasPorPeriodo(inicio, fim))
                    linhas.add(new Object[]{r.getMes(), r.getQuantidadeConsultas(), r.getValorTotal()});
            }
            case 5 -> {
                colunas = new String[]{"Código", "Procedimento", "Registros", "Quantidade", "Valor total"};
                for (var r : controller.procedimentosMaisRealizados())
                    linhas.add(new Object[]{r.getCodigoProcedimento(), r.getNomeProcedimento(), r.getTotalRegistros(), r.getQuantidadeRealizada(), r.getValorTotal()});
            }
            case 6 -> {
                colunas = new String[]{"Mês", "Pagamentos", "Faturamento recebido"};
                for (var r : controller.faturamentoMensal())
                    linhas.add(new Object[]{r.getMes(), r.getQuantidadePagamentos(), r.getFaturamento()});
            }
            case 7 -> {
                colunas = new String[]{"Forma de pagamento", "Quantidade", "Total recebido"};
                for (var r : controller.formasPagamento())
                    linhas.add(new Object[]{r.getFormaPagamento(), r.getQuantidade(), r.getTotalRecebido()});
            }
            case 8 -> {
                colunas = new String[]{"Código", "Data", "Animal", "Veterinário", "Consulta", "Valor", "Forma"};
                for (var r : controller.pagamentosDetalhados())
                    linhas.add(new Object[]{r.getCodigoPagamento(), r.getDataPagamento(), r.getNomeAnimal(), r.getNomeVeterinario(), r.getCodigoConsulta(), r.getValor(), r.getFormaPagamento()});
            }
            case 9 -> {
                colunas = new String[]{"Código da vacina", "Vacina", "Fabricante", "Data da aplicação", "Valor de referência"};
                for (var r : controller.vacinasPorAnimal(codigoAnimal))
                    linhas.add(new Object[]{r.getCodigoVacina(), r.getNomeVacina(), r.getFabricante(), r.getDataAplicacao(), r.getValorReferencia()});
            }
            default -> throw new IllegalArgumentException("Relatório desconhecido.");
        }
        String filtros = switch (tipo) {
            case 4 -> "Período de " + inicio + " até " + fim;
            case 9 -> "Animal de código " + codigoAnimal;
            default -> "nenhum";
        };
        return new Resultado(TIPOS[tipo], colunas, linhas, filtros, tipo);
    }

    private void exibir(Resultado resultado) {
        ultimoTitulo = resultado.titulo();
        ultimoFiltro = resultado.filtros();
        ultimoTipo = resultado.tipo();
        legenda.setText(ultimoTitulo);
        modelo.setRowCount(0);
        modelo.setColumnIdentifiers(resultado.colunas());
        for (Object[] linha : resultado.linhas()) modelo.addRow(linha);
        botaoExportar.setEnabled(modelo.getRowCount() > 0);
        botaoPdf.setEnabled(modelo.getRowCount() > 0);
        montarGraficoIntegrado();
        atualizarBotaoGrafico();
        status.setText(modelo.getRowCount() + " registro(s) exibido(s). "
                + "Relatório somente para consulta; não modifica dados.");
    }

    // Gráficos disponíveis: animais por espécie, mais atendidos, veterinários,
    // procedimentos, faturamento e formas de pagamento.
    private boolean tipoTemGrafico(int tipo) {
        return tipo == 1 || tipo == 2 || tipo == 3
                || tipo == 5 || tipo == 6 || tipo == 7;
    }

    private void atualizarBotaoGrafico() {
        int tipo = comboTipo.getSelectedIndex();
        boolean habilitado = !carregando && tipoTemGrafico(tipo)
                && ultimoTipo == tipo && graficoAtual != null
                && modelo.getRowCount() > 0;

        if (!habilitado && abasResultados.getSelectedIndex() == 1) {
            abasResultados.setSelectedIndex(0);
        }
        abasResultados.setEnabledAt(1, habilitado);
        botaoGrafico.setEnabled(habilitado);
        botaoSalvarGrafico.setEnabled(habilitado);
    }

    private static JLabel criarAvisoGrafico(String mensagem) {
        JLabel aviso = new JLabel(mensagem, SwingConstants.CENTER);
        aviso.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        aviso.setForeground(new Color(95, 111, 125));
        return aviso;
    }

    // Reaproveita os resultados já carregados: não consulta o MySQL novamente.
    private void montarGraficoIntegrado() {
        graficoAtual = null;
        areaGrafico.removeAll();
        abasResultados.setSelectedIndex(0);

        if (!tipoTemGrafico(ultimoTipo) || modelo.getRowCount() == 0) {
            areaGrafico.add(criarAvisoGrafico(
                    "Este relatório não possui gráfico ou ainda não tem dados."));
        } else {
            try {
                graficoAtual = switch (ultimoTipo) {
                    case 1 -> GraficoPetVida.criarGraficoAnimaisPorEspecie(
                            extrairQuantidades(0, 1, -1, Integer.MAX_VALUE));
                    case 2 -> GraficoPetVida.criarGraficoAnimaisMaisAtendidos(
                            extrairQuantidades(1, 3, 0, 12));
                    case 3 -> GraficoPetVida.criarGraficoConsultasPorVeterinario(
                            extrairQuantidades(1, 2, 0, Integer.MAX_VALUE));
                    case 5 -> GraficoPetVida.criarGraficoProcedimentosMaisRealizados(
                            extrairQuantidades(1, 3, 0, 12));
                    case 6 -> GraficoPetVida.criarGraficoFaturamentoMensal(
                            extrairFaturamentoMensal());
                    case 7 -> GraficoPetVida.criarGraficoFormasPagamento(
                            extrairQuantidades(0, 1, -1, Integer.MAX_VALUE));
                    default -> null;
                };
                if (graficoAtual != null) {
                    // Evita que o ChartPanel se estenda ate a altura total do modulo.
                    // A largura ocupa a area util, mas a altura permanece controlada.
                    int altura = switch (ultimoTipo) {
                        case 2, 5 -> 420; // Rankings: ate 12 categorias
                        case 3 -> 395;    // Consultas por veterinario
                        case 6 -> 375;    // Faturamento mensal
                        default -> 350;   // Graficos de pizza
                    };
                    graficoAtual.setPreferredSize(new Dimension(850, altura));
                    graficoAtual.setMinimumSize(new Dimension(310, 270));
                    graficoAtual.setMaximumDrawWidth(2000);
                    graficoAtual.setMaximumDrawHeight(1200);
                    graficoAtual.setMouseWheelEnabled(true);

                    GridBagConstraints posicao = new GridBagConstraints();
                    posicao.gridx = 0;
                    posicao.gridy = 0;
                    posicao.weightx = 1.0;
                    posicao.weighty = 1.0;
                    posicao.fill = GridBagConstraints.HORIZONTAL;
                    posicao.anchor = GridBagConstraints.NORTH;
                    posicao.insets = new Insets(8, 8, 12, 8);
                    areaGrafico.add(graficoAtual, posicao);
                }
            } catch (RuntimeException ex) {
                graficoAtual = null;
                areaGrafico.add(criarAvisoGrafico(
                        "Não foi possível criar o gráfico: " + ex.getMessage()));
            }
        }
        areaGrafico.revalidate();
        areaGrafico.repaint();
    }

    // Alterna para o gráfico dentro da mesma janela, sem abrir um JDialog.
    private void visualizarGrafico() {
        if (botaoGrafico.isEnabled()) {
            abasResultados.setSelectedIndex(1);
        }
    }

    private Map<String, Integer> extrairQuantidades(
            int colunaNome, int colunaTotal, int colunaCodigo, int limite) {
        Map<String, Integer> dados = new LinkedHashMap<>();
        for (int i = 0; i < modelo.getRowCount() && dados.size() < limite; i++) {
            Object nome = modelo.getValueAt(i, colunaNome);
            Object total = modelo.getValueAt(i, colunaTotal);
            if (nome == null || !(total instanceof Number numero)) continue;
            String rotulo = nome.toString();
            if (colunaCodigo >= 0) {
                Object codigo = modelo.getValueAt(i, colunaCodigo);
                if (codigo != null) rotulo += " (#" + codigo + ")";
            }
            dados.put(rotulo, numero.intValue());
        }
        return dados;
    }

    private Map<String, BigDecimal> extrairFaturamentoMensal() {
        // YYYY-MM em ordem alfabética corresponde à ordem cronológica.
        Map<String, BigDecimal> dados = new java.util.TreeMap<>();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Object mes = modelo.getValueAt(i, 0);
            Object recebido = modelo.getValueAt(i, 2);
            if (mes != null && recebido instanceof BigDecimal valor) {
                dados.put(mes.toString(), valor);
            } else if (mes != null && recebido instanceof Number valor) {
                dados.put(mes.toString(), new BigDecimal(valor.toString()));
            }
        }
        return dados;
    }

    private void salvarGraficoPng(ChartPanel painelGrafico) {
        try {
            Path arquivo = obterArquivoRelatorio("png");
            ChartUtils.saveChartAsPNG(arquivo.toFile(),
                    painelGrafico.getChart(), 1400, 850);
            status.setText("Gráfico PNG salvo em: " + arquivo);
            JOptionPane.showMessageDialog(this,
                    "Gráfico salvo com sucesso!\n" + arquivo,
                    "Exportação concluída", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | RuntimeException ex) {
            mostrarErro("Não foi possível salvar o gráfico PNG: " + ex.getMessage());
        }
    }

    // EXPORTAR CSV DIRETAMENTE NA PASTA PADRÃO
    private void exportarCsv() {
        if (carregando || modelo.getRowCount() == 0) return;

        try {
            Path arquivo = obterArquivoRelatorio("csv");

            try (BufferedWriter w = Files.newBufferedWriter(
                    arquivo, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW,
                    StandardOpenOption.WRITE)) {
                w.write('\uFEFF'); // BOM para o Excel reconhecer UTF-8
                for (int c = 0; c < modelo.getColumnCount(); c++) {
                    if (c > 0) w.write(';');
                    w.write(csv(modelo.getColumnName(c)));
                }
                w.newLine();
                // Usa a ordem original do resultado, independentemente da ordenação visual.
                for (int r = 0; r < modelo.getRowCount(); r++) {
                    for (int c = 0; c < modelo.getColumnCount(); c++) {
                        if (c > 0) w.write(';');
                        Object valor = modelo.getValueAt(r, c);
                        w.write(csv(valor == null ? "" : valor.toString()));
                    }
                    w.newLine();
                }
            }

            status.setText("CSV salvo em: " + arquivo);
            JOptionPane.showMessageDialog(this,
                    "Relatório exportado com sucesso!\n" + arquivo,
                    "Exportação concluída", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | SecurityException e) {
            status.setText("Erro ao gerar o arquivo CSV.");
            mostrarErro("Erro ao exportar CSV: " + e.getMessage());
        }
    }

    // EXPORTAR PDF - FORMATO A4, TABELAS COM PAGINACAO E ACENTOS
    private void exportarPdf() {
        if (carregando || modelo.getRowCount() == 0) return;

        final Path arquivo;
        try {
            arquivo = obterArquivoRelatorio("pdf");
        } catch (IOException | SecurityException ex) {
            mostrarErro("Não foi possível preparar a pasta de relatórios: "
                    + ex.getMessage());
            return;
        }

        // Copia os dados NO EDT e respeita a ordenação da tabela visível.
        List<String> colunas = new ArrayList<>();
        for (int c = 0; c < modelo.getColumnCount(); c++) {
            colunas.add(modelo.getColumnName(c));
        }
        List<List<String>> linhas = new ArrayList<>();
        for (int r = 0; r < tabela.getRowCount(); r++) {
            int indice = tabela.convertRowIndexToModel(r);
            List<String> valores = new ArrayList<>();
            for (int c = 0; c < modelo.getColumnCount(); c++) {
                Object valor = modelo.getValueAt(indice, c);
                if (valor instanceof BigDecimal bd) {
                    valores.add(NumberFormat.getCurrencyInstance(PT_BR).format(bd));
                } else if (valor instanceof LocalDate data) {
                    valores.add(data.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                } else {
                    valores.add(valor == null ? "" : valor.toString());
                }
            }
            linhas.add(List.copyOf(valores));
        }

        String nota = switch (ultimoTipo) {
            case 0, 6, 7, 8 -> "Faturamento recebido corresponde aos pagamentos registrados.";
            case 4 -> "Valor das consultas não inclui procedimentos adicionais.";
            case 9 -> "Valor de referência da vacina é o valor atual do catálogo.";
            default -> "Dados obtidos dos registros do sistema PetVida.";
        };

        String titulo = ultimoTitulo;
        String filtro = ultimoFiltro;
        carregando = true;
        botaoGerar.setEnabled(false);
        botaoExportar.setEnabled(false);
        botaoPdf.setEnabled(false);
        atualizarBotaoGrafico();
        status.setText("Gerando o arquivo PDF...");

        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception {
                RelatorioPdfExporter.exportar(
                        arquivo, titulo, filtro, nota, colunas, linhas);
                return null;
            }
            @Override protected void done() {
                carregando = false;
                botaoGerar.setEnabled(true);
                botaoExportar.setEnabled(modelo.getRowCount() > 0);
                botaoPdf.setEnabled(modelo.getRowCount() > 0);
                atualizarBotaoGrafico();
                try {
                    get();
                    status.setText("PDF salvo em: " + arquivo);
                    JOptionPane.showMessageDialog(RelatorioView.this,
                            "PDF gerado com sucesso!\n" + arquivo,
                            "Exportação concluída", JOptionPane.INFORMATION_MESSAGE);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    status.setText("Geração do PDF interrompida.");
                    mostrarErro("Geração do PDF interrompida.");
                } catch (ExecutionException ex) {
                    status.setText("Erro ao gerar o arquivo PDF.");
                    Throwable causa = ex.getCause();
                    mostrarErro("Não foi possível gerar o PDF: " +
                            (causa == null ? ex.getMessage() : causa.getMessage()));
                }
            }
        }.execute();
    }

    private static String csv(String valor) {
        // Evita também interpretação de valores como fórmulas na planilha.
        if (!valor.isEmpty() && "=+-@".indexOf(valor.charAt(0)) >= 0)
            valor = "'" + valor;
        return "\"" + valor.replace("\"", "\"\"") + "\"";
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem,
                "PetVida — Relatórios", JOptionPane.ERROR_MESSAGE);
    }
    // PASTA PADRÃO PARA SALVAR OS RELATÓRIOS
    private File obterPastaRelatorios() throws IOException {
        // No Windows, utiliza a pasta de Área de Trabalho do sistema.
        File areaTrabalho = FileSystemView.getFileSystemView()
                .getHomeDirectory();

        File pasta = new File(areaTrabalho, "Relatório_PetVida");
        Files.createDirectories(pasta.toPath());
        return pasta;
    }

    // NOME PADRONIZADO COM DATA E HORA PARA PRESERVAR O HISTÓRICO
    private Path obterArquivoRelatorio(String extensao) throws IOException {
        String nome = Normalizer.normalize(ultimoTitulo, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(PT_BR)
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_+|_+$", "");

        String dataHora = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS"));

        Path pasta = obterPastaRelatorios().toPath();
        String base = "petvida_" + nome + "_" + dataHora;
        Path arquivo = pasta.resolve(base + "." + extensao);

        // Evita nomes repetidos se já existir um arquivo com o mesmo horário.
        int contador = 1;
        while (Files.exists(arquivo)) {
            arquivo = pasta.resolve(base + "_" + contador++ + "." + extensao);
        }

        return arquivo;
    }
}