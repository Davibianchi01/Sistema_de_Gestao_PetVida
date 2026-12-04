package br.com.petvida.view;

import br.com.petvida.controller.ConsultaController;
import br.com.petvida.controller.ProcedimentoController;
import br.com.petvida.dto.ConsultaDTO;
import br.com.petvida.dto.ProcedimentoDTO;
import br.com.petvida.dto.ProcedimentoRealizadoDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Tela com duas abas: catalogo de procedimentos e realizados nas consultas.
 * Toda persistencia acontece por meio do Controller, BO e DAO.
 */
public class ProcedimentoView extends JFrame {

    private final ProcedimentoController controller = new ProcedimentoController();
    private final ConsultaController consultaController = new ConsultaController();

    // ABA 1 - CATALOGO
    private final JTextField pBusca = new JTextField(10);
    private final JTextField pCodigo = new JTextField();
    private final JTextField pNome = new JTextField();
    private final JTextField pDescricao = new JTextField();
    private final JTextField pValor = new JTextField();

    private final DefaultTableModel pModelo = new DefaultTableModel(
            new Object[]{"Codigo", "Nome", "Descricao", "Valor padrao"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable pTabela = new JTable(pModelo);
    private boolean alterandoCatalogo;

    // ABA 2 - REALIZADOS
    private final JTextField rBusca = new JTextField(10);
    private final JTextField rCodigo = new JTextField();
    private final JTextField rQuantidade = new JTextField();
    private final JTextField rValor = new JTextField();
    private final JTextField rObservacao = new JTextField();
    private final JComboBox<ConsultaDTO> rConsulta = new JComboBox<>();
    private final JComboBox<ProcedimentoDTO> rProcedimento = new JComboBox<>();
    private final JLabel resumo = new JLabel("Selecione uma consulta para calcular o total.");

    private final DefaultTableModel rModelo = new DefaultTableModel(
            new Object[]{"Codigo", "Consulta", "Procedimento", "Quantidade",
                    "Valor unitario", "Subtotal", "Observacao"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable rTabela = new JTable(rModelo);
    private boolean alterandoRealizados;
    private boolean preenchendoRealizado;

    public ProcedimentoView() {
        setTitle("PetVida - Procedimentos e Servicos Realizados");
        setSize(1150, 700);
        setMinimumSize(new Dimension(900, 570));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Catalogo de Procedimentos", montarAbaCatalogo());
        abas.addTab("Procedimentos Realizados", montarAbaRealizados());
        setContentPane(abas);

        configurarRenderizadores();
        rProcedimento.addActionListener(e -> {
            if (preenchendoRealizado) return;
            ProcedimentoDTO p = (ProcedimentoDTO) rProcedimento.getSelectedItem();
            if (p != null && p.getValorPadrao() != null) {
                rValor.setText(p.getValorPadrao().toPlainString());
            }
        });

        carregarOpcoes();
        listarProcedimentos();
        listarRealizados();
    }

    private JPanel painelPrincipal() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));
        return painel;
    }

    private static JLabel titulo(String texto) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));
        return label;
    }

    private JPanel montarAbaCatalogo() {
        JPanel principal = painelPrincipal();
        JPanel cabecalho = new JPanel(new BorderLayout(5, 10));
        cabecalho.add(titulo("CATALOGO DE PROCEDIMENTOS"), BorderLayout.NORTH);

        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");
        busca.add(new JLabel("Codigo:"));
        busca.add(pBusca);
        busca.add(btnBuscar);
        busca.add(btnListar);
        cabecalho.add(busca, BorderLayout.SOUTH);
        principal.add(cabecalho, BorderLayout.NORTH);

        pTabela.setRowHeight(27);
        pTabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        principal.add(new JScrollPane(pTabela), BorderLayout.CENTER);

        pCodigo.setEditable(false);
        pCodigo.setToolTipText("Codigo gerado automaticamente pelo MySQL");
        JPanel formulario = new JPanel(new GridLayout(2, 4, 10, 6));
        formulario.add(new JLabel("Codigo (automatico):"));
        formulario.add(new JLabel("Nome:"));
        formulario.add(new JLabel("Descricao:"));
        formulario.add(new JLabel("Valor padrao (R$):"));
        formulario.add(pCodigo);
        formulario.add(pNome);
        formulario.add(pDescricao);
        formulario.add(pValor);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        JButton cadastrar = new JButton("Cadastrar");
        JButton atualizar = new JButton("Atualizar");
        JButton excluir = new JButton("Excluir");
        JButton limpar = new JButton("Limpar");
        botoes.add(cadastrar);
        botoes.add(atualizar);
        botoes.add(excluir);
        botoes.add(limpar);

        JPanel inferior = new JPanel(new BorderLayout(5, 8));
        inferior.setBorder(BorderFactory.createTitledBorder("Dados do Procedimento"));
        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);
        principal.add(inferior, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarProcedimento());
        btnListar.addActionListener(e -> listarProcedimentos());
        cadastrar.addActionListener(e -> cadastrarProcedimento());
        atualizar.addActionListener(e -> atualizarProcedimento());
        excluir.addActionListener(e -> excluirProcedimento());
        limpar.addActionListener(e -> limparCatalogo());
        pTabela.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting() || alterandoCatalogo || pTabela.getSelectedRow() < 0) return;
            int linha = pTabela.getSelectedRow();
            pCodigo.setText(celula(pModelo, linha, 0));
            pNome.setText(celula(pModelo, linha, 1));
            pDescricao.setText(celula(pModelo, linha, 2));
            pValor.setText(celula(pModelo, linha, 3));
        });
        return principal;
    }

    private JPanel montarAbaRealizados() {
        JPanel principal = painelPrincipal();
        JPanel cabecalho = new JPanel(new BorderLayout(5, 10));
        cabecalho.add(titulo("PROCEDIMENTOS REALIZADOS NAS CONSULTAS"), BorderLayout.NORTH);

        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBuscar = new JButton("Buscar Codigo");
        JButton btnFiltrar = new JButton("Filtrar pela Consulta");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnRecarregar = new JButton("Atualizar Cadastros");
        busca.add(new JLabel("Codigo:"));
        busca.add(rBusca);
        busca.add(btnBuscar);
        busca.add(btnFiltrar);
        busca.add(btnListar);
        busca.add(btnRecarregar);
        cabecalho.add(busca, BorderLayout.SOUTH);
        principal.add(cabecalho, BorderLayout.NORTH);

        rTabela.setRowHeight(27);
        rTabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        principal.add(new JScrollPane(rTabela), BorderLayout.CENTER);

        JPanel formulario = new JPanel(new GridLayout(3, 4, 10, 8));
        formulario.add(new JLabel("Codigo realizado:"));
        formulario.add(rCodigo);
        formulario.add(new JLabel("Consulta:"));
        formulario.add(rConsulta);
        formulario.add(new JLabel("Procedimento:"));
        formulario.add(rProcedimento);
        formulario.add(new JLabel("Quantidade:"));
        formulario.add(rQuantidade);
        formulario.add(new JLabel("Valor unitario (R$):"));
        formulario.add(rValor);
        formulario.add(new JLabel("Observacao:"));
        formulario.add(rObservacao);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        JButton cadastrar = new JButton("Registrar Realizado");
        JButton atualizar = new JButton("Atualizar");
        JButton excluir = new JButton("Excluir");
        JButton limpar = new JButton("Limpar");
        JButton total = new JButton("Calcular Total da Consulta");
        botoes.add(cadastrar);
        botoes.add(atualizar);
        botoes.add(excluir);
        botoes.add(limpar);
        botoes.add(total);

        JPanel painelResumo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelResumo.add(resumo);

        JPanel inferior = new JPanel(new BorderLayout(5, 5));
        inferior.setBorder(BorderFactory.createTitledBorder("Registro de Procedimentos Realizados"));
        inferior.add(formulario, BorderLayout.NORTH);
        inferior.add(botoes, BorderLayout.CENTER);
        inferior.add(painelResumo, BorderLayout.SOUTH);
        principal.add(inferior, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarRealizado());
        btnFiltrar.addActionListener(e -> filtrarConsulta());
        btnListar.addActionListener(e -> listarRealizados());
        btnRecarregar.addActionListener(e -> carregarOpcoes());
        cadastrar.addActionListener(e -> cadastrarRealizado());
        atualizar.addActionListener(e -> atualizarRealizado());
        excluir.addActionListener(e -> excluirRealizado());
        limpar.addActionListener(e -> limparRealizado());
        total.addActionListener(e -> mostrarResumo());

        rTabela.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting() || alterandoRealizados || rTabela.getSelectedRow() < 0) return;
            int linha = rTabela.getSelectedRow();
            preenchendoRealizado = true;
            try {
                rCodigo.setText(celula(rModelo, linha, 0));
                selecionarConsulta(Integer.parseInt(celula(rModelo, linha, 1)));
                selecionarProcedimento(Integer.parseInt(celula(rModelo, linha, 2)));
                rQuantidade.setText(celula(rModelo, linha, 3));
                rValor.setText(celula(rModelo, linha, 4));
                rObservacao.setText(celula(rModelo, linha, 6));
                rCodigo.setEditable(false);
            } finally {
                preenchendoRealizado = false;
            }
        });
        return principal;
    }

    private void configurarRenderizadores() {
        rConsulta.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof ConsultaDTO c) {
                    setText(c.getCodigo() + " - " + c.getDataConsulta() + " (Animal " + c.getCodigoAnimal() + ")");
                } else setText("Selecione uma consulta");
                return this;
            }
        });
        rProcedimento.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof ProcedimentoDTO p) setText(p.getCodigo() + " - " + p.getNome());
                else setText("Selecione um procedimento");
                return this;
            }
        });
    }

    private static String celula(DefaultTableModel m, int linha, int coluna) {
        Object obj = m.getValueAt(linha, coluna);
        return obj == null ? "" : obj.toString();
    }

    private static BigDecimal lerValor(JTextField campo) {
        return new BigDecimal(campo.getText().trim().replace(',', '.'));
    }

    private void erro(Exception e) {
        String mensagem = e.getMessage() == null ? "Operacao nao concluida." : e.getMessage();
        if (e instanceof SQLException sql && sql.getSQLState() != null &&
                sql.getSQLState().startsWith("23")) {
            mensagem = "Operacao bloqueada por relacionamento ou dado duplicado no MySQL. " + mensagem;
        }
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private int idSelecionado(JTable tabela, DefaultTableModel modelo) {
        int linha = tabela.getSelectedRow();
        if (linha < 0) throw new IllegalArgumentException("Selecione um registro na tabela.");
        return Integer.parseInt(celula(modelo, linha, 0));
    }

    // ---- CATALOGO ---------------------------------------------------------
    private void mostrarProcedimentos(List<ProcedimentoDTO> lista) {
        alterandoCatalogo = true;
        try {
            pTabela.clearSelection();
            pModelo.setRowCount(0);
            for (ProcedimentoDTO p : lista) {
                pModelo.addRow(new Object[]{p.getCodigo(), p.getNome(), p.getDescricao(), p.getValorPadrao()});
            }
        } finally {
            alterandoCatalogo = false;
        }
    }

    private void listarProcedimentos() {
        try {
            mostrarProcedimentos(controller.listarProcedimentos());
            limparCatalogo();
        } catch (SQLException e) { erro(e); }
    }

    private void buscarProcedimento() {
        try {
            int id = Integer.parseInt(pBusca.getText().trim());
            ProcedimentoDTO p = controller.buscarProcedimento(id);
            if (p == null) {
                mostrarProcedimentos(List.of());
                limparCatalogo();
                JOptionPane.showMessageDialog(this, "Procedimento nao encontrado.");
            } else {
                mostrarProcedimentos(List.of(p));
                pTabela.setRowSelectionInterval(0, 0);
            }
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private ProcedimentoDTO lerCatalogo(int id) {
        String descricao = pDescricao.getText().trim();
        return new ProcedimentoDTO(id, pNome.getText().trim(),
                descricao.isEmpty() ? null : descricao, lerValor(pValor));
    }

    private void cadastrarProcedimento() {
        try {
            if (pTabela.getSelectedRow() >= 0) {
                throw new IllegalArgumentException("Clique em Limpar para cadastrar um novo procedimento.");
            }
            int id = controller.cadastrarProcedimento(lerCatalogo(0));
            JOptionPane.showMessageDialog(this, "Procedimento cadastrado! Codigo gerado: " + id);
            listarProcedimentos();
            carregarOpcoes();
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void atualizarProcedimento() {
        try {
            int id = idSelecionado(pTabela, pModelo);
            if (controller.atualizarProcedimento(lerCatalogo(id))) {
                JOptionPane.showMessageDialog(this, "Procedimento atualizado!");
                listarProcedimentos();
                carregarOpcoes();
            } else JOptionPane.showMessageDialog(this, "Procedimento nao encontrado.");
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void excluirProcedimento() {
        try {
            int id = idSelecionado(pTabela, pModelo);
            int confirmacao = JOptionPane.showConfirmDialog(this,
                    "Excluir procedimento " + id + "? Registros vinculados podem impedir a exclusao.",
                    "Confirmar exclusao", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirmacao != JOptionPane.YES_OPTION) return;
            if (controller.excluirProcedimento(id)) {
                JOptionPane.showMessageDialog(this, "Procedimento excluido!");
                listarProcedimentos();
                carregarOpcoes();
            } else JOptionPane.showMessageDialog(this, "Procedimento nao encontrado.");
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void limparCatalogo() {
        pTabela.clearSelection();
        pCodigo.setText("");
        pNome.setText("");
        pDescricao.setText("");
        pValor.setText("");
    }

    // ---- REALIZADOS -------------------------------------------------------
    private void carregarOpcoes() {
        preenchendoRealizado = true;
        try {
            int idConsulta = rConsulta.getSelectedItem() instanceof ConsultaDTO c ? c.getCodigo() : -1;
            int idProcedimento = rProcedimento.getSelectedItem() instanceof ProcedimentoDTO p ? p.getCodigo() : -1;
            List<ConsultaDTO> consultas = consultaController.listarConsultas();
            List<ProcedimentoDTO> procedimentos = controller.listarProcedimentos();
            rConsulta.removeAllItems();
            rProcedimento.removeAllItems();
            for (ConsultaDTO c : consultas) rConsulta.addItem(c);
            for (ProcedimentoDTO p : procedimentos) rProcedimento.addItem(p);
            selecionarConsulta(idConsulta);
            selecionarProcedimento(idProcedimento);
        } catch (SQLException e) {
            erro(e);
        } finally {
            preenchendoRealizado = false;
        }
    }

    private void selecionarConsulta(int id) {
        rConsulta.setSelectedIndex(-1);
        for (int i = 0; i < rConsulta.getItemCount(); i++) {
            if (rConsulta.getItemAt(i).getCodigo() == id) {
                rConsulta.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selecionarProcedimento(int id) {
        rProcedimento.setSelectedIndex(-1);
        for (int i = 0; i < rProcedimento.getItemCount(); i++) {
            if (rProcedimento.getItemAt(i).getCodigo() == id) {
                rProcedimento.setSelectedIndex(i);
                return;
            }
        }
    }

    private void mostrarRealizados(List<ProcedimentoRealizadoDTO> lista) {
        alterandoRealizados = true;
        try {
            rTabela.clearSelection();
            rModelo.setRowCount(0);
            for (ProcedimentoRealizadoDTO r : lista) {
                rModelo.addRow(new Object[]{r.getCodigo(), r.getCodigoConsulta(),
                        r.getCodigoProcedimento(), r.getQuantidade(), r.getValorUnitario(),
                        r.calcularSubtotal(), r.getObservacao()});
            }
        } finally {
            alterandoRealizados = false;
        }
    }

    private void listarRealizados() {
        try {
            mostrarRealizados(controller.listarRealizados());
            limparRealizado();
        } catch (SQLException e) { erro(e); }
    }

    private void buscarRealizado() {
        try {
            int id = Integer.parseInt(rBusca.getText().trim());
            ProcedimentoRealizadoDTO r = controller.buscarRealizado(id);
            if (r == null) {
                mostrarRealizados(List.of());
                limparRealizado();
                JOptionPane.showMessageDialog(this, "Realizado nao encontrado.");
            } else {
                mostrarRealizados(List.of(r));
                rTabela.setRowSelectionInterval(0, 0);
            }
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void filtrarConsulta() {
        try {
            ConsultaDTO c = (ConsultaDTO) rConsulta.getSelectedItem();
            if (c == null) throw new IllegalArgumentException("Selecione uma consulta.");
            int codigoConsulta = c.getCodigo();
            mostrarRealizados(controller.listarPorConsulta(codigoConsulta));
            limparRealizado();
            selecionarConsulta(codigoConsulta);
            resumo.setText("Procedimentos da consulta " + codigoConsulta + ": R$ " +
                    controller.totalProcedimentos(codigoConsulta).toPlainString());
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private ProcedimentoRealizadoDTO lerRealizado(int codigo) {
        ConsultaDTO consulta = (ConsultaDTO) rConsulta.getSelectedItem();
        ProcedimentoDTO procedimento = (ProcedimentoDTO) rProcedimento.getSelectedItem();
        if (consulta == null) throw new IllegalArgumentException("Selecione uma consulta.");
        if (procedimento == null) throw new IllegalArgumentException("Selecione um procedimento.");
        String obs = rObservacao.getText().trim();
        return new ProcedimentoRealizadoDTO(codigo, consulta.getCodigo(), procedimento.getCodigo(),
                Integer.parseInt(rQuantidade.getText().trim()), lerValor(rValor),
                obs.isEmpty() ? null : obs);
    }

    private void cadastrarRealizado() {
        try {
            if (rTabela.getSelectedRow() >= 0) {
                throw new IllegalArgumentException("Clique em Limpar para registrar um novo realizado.");
            }
            int codigo = Integer.parseInt(rCodigo.getText().trim());
            controller.cadastrarRealizado(lerRealizado(codigo));
            JOptionPane.showMessageDialog(this, "Procedimento realizado registrado!");
            listarRealizados();
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void atualizarRealizado() {
        try {
            int id = idSelecionado(rTabela, rModelo);
            if (controller.atualizarRealizado(lerRealizado(id))) {
                JOptionPane.showMessageDialog(this, "Realizado atualizado!");
                listarRealizados();
            } else JOptionPane.showMessageDialog(this, "Realizado nao encontrado.");
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void excluirRealizado() {
        try {
            int id = idSelecionado(rTabela, rModelo);
            int confirmacao = JOptionPane.showConfirmDialog(this,
                    "Excluir o procedimento realizado de codigo " + id + "?",
                    "Confirmar exclusao", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirmacao != JOptionPane.YES_OPTION) return;
            if (controller.excluirRealizado(id)) {
                JOptionPane.showMessageDialog(this, "Realizado excluido!");
                listarRealizados();
            } else JOptionPane.showMessageDialog(this, "Realizado nao encontrado.");
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void mostrarResumo() {
        try {
            ConsultaDTO c = (ConsultaDTO) rConsulta.getSelectedItem();
            if (c == null) throw new IllegalArgumentException("Selecione uma consulta.");
            BigDecimal procedimentos = controller.totalProcedimentos(c.getCodigo());
            BigDecimal geral = controller.totalComConsulta(c.getCodigo());
            resumo.setText("Consulta " + c.getCodigo() + " | Procedimentos: R$ " +
                    procedimentos.toPlainString() + " | Consulta + procedimentos: R$ " + geral.toPlainString());
        } catch (SQLException | IllegalArgumentException e) { erro(e); }
    }

    private void limparRealizado() {
        rTabela.clearSelection();
        preenchendoRealizado = true;
        try {
            rCodigo.setText("");
            rQuantidade.setText("");
            rValor.setText("");
            rObservacao.setText("");
            rConsulta.setSelectedIndex(-1);
            rProcedimento.setSelectedIndex(-1);
            rCodigo.setEditable(true);
            resumo.setText("Selecione uma consulta para calcular o total.");
        } finally {
            preenchendoRealizado = false;
        }
    }
}