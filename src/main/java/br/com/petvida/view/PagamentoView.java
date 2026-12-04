package br.com.petvida.view;

import br.com.petvida.controller.ConsultaController;
import br.com.petvida.controller.PagamentoController;
import br.com.petvida.dto.ConsultaDTO;
import br.com.petvida.dto.PagamentoDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class PagamentoView extends JFrame {

    private final PagamentoController controller = new PagamentoController();
    private final ConsultaController consultaController = new ConsultaController();

    private final JTextField campoBusca = new JTextField(10);
    private final JTextField campoCodigo = new JTextField();
    private final JTextField campoData = new JTextField();
    private final JTextField campoValor = new JTextField();
    private final JComboBox<ConsultaDTO> campoConsulta = new JComboBox<>();
    private final JComboBox<String> campoForma = new JComboBox<>(new String[]{
            "Pix", "Dinheiro", "Cartao de credito", "Cartao de debito",
            "Transferencia", "Boleto", "Outro"
    });
    private final JLabel labelTotal = new JLabel("Total do atendimento: selecione uma consulta");

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Codigo", "Consulta", "Data", "Forma de pagamento", "Valor (R$)"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) { return false; }
    };
    private final JTable tabela = new JTable(modelo);
    private boolean atualizandoTabela = false;

    public PagamentoView() {
        setTitle("PetVida - Gerenciamento de Pagamentos");
        setSize(1080, 640);
        setMinimumSize(new Dimension(850, 510));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        iniciarComponentes();
        carregarConsultas();
        listarPagamentos();
    }

    private void iniciarComponentes() {
        JPanel principal = new JPanel(new BorderLayout(12, 12));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(principal);

        JLabel titulo = new JLabel("GERENCIAMENTO DE PAGAMENTOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnRecarregar = new JButton("Atualizar Consultas");
        painelBusca.add(new JLabel("Codigo do pagamento:"));
        painelBusca.add(campoBusca);
        painelBusca.add(btnBuscar);
        painelBusca.add(btnListar);
        painelBusca.add(btnRecarregar);

        JPanel topo = new JPanel(new BorderLayout(5, 8));
        topo.add(titulo, BorderLayout.NORTH);
        topo.add(painelBusca, BorderLayout.SOUTH);
        principal.add(topo, BorderLayout.NORTH);

        tabela.setRowHeight(27);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(false);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(90);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(190);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(120);
        principal.add(new JScrollPane(tabela), BorderLayout.CENTER);

        campoConsulta.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor,
                    int indice, boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, selecionado, foco);
                if (valor instanceof ConsultaDTO c) {
                    setText("Consulta " + c.getCodigo() + " | " + c.getDataConsulta()
                            + " | R$ " + c.getValor());
                } else {
                    setText("Selecione uma consulta");
                }
                return this;
            }
        });

        campoForma.setEditable(true);
        campoForma.setSelectedIndex(-1);
        JPanel formulario = new JPanel(new GridLayout(3, 4, 12, 8));
        formulario.add(new JLabel("Codigo:"));
        formulario.add(campoCodigo);
        formulario.add(new JLabel("Consulta:"));
        formulario.add(campoConsulta);
        formulario.add(new JLabel("Data pagamento (AAAA-MM-DD):"));
        formulario.add(campoData);
        formulario.add(new JLabel("Valor pago (R$):"));
        formulario.add(campoValor);
        formulario.add(new JLabel("Forma de pagamento:"));
        formulario.add(campoForma);
        formulario.add(new JLabel(""));
        formulario.add(new JLabel(""));

        JButton btnUsarTotal = new JButton("Usar Total do Atendimento");
        JPanel painelTotal = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelTotal.add(labelTotal);
        painelTotal.add(btnUsarTotal);

        JButton btnCadastrar = new JButton("Cadastrar Pagamento");
        JButton btnAtualizar = new JButton("Atualizar Pagamento");
        JButton btnExcluir = new JButton("Excluir Pagamento");
        JButton btnLimpar = new JButton("Limpar Campos");
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel baseFormulario = new JPanel(new BorderLayout(4, 8));
        baseFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Pagamento"));
        baseFormulario.add(formulario, BorderLayout.NORTH);
        JPanel abaixo = new JPanel(new BorderLayout());
        abaixo.add(painelTotal, BorderLayout.NORTH);
        abaixo.add(botoes, BorderLayout.SOUTH);
        baseFormulario.add(abaixo, BorderLayout.SOUTH);
        principal.add(baseFormulario, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarPagamento());
        btnListar.addActionListener(e -> listarPagamentos());
        btnRecarregar.addActionListener(e -> carregarConsultas());
        btnUsarTotal.addActionListener(e -> usarTotalAtendimento());
        btnCadastrar.addActionListener(e -> cadastrarPagamento());
        btnAtualizar.addActionListener(e -> atualizarPagamento());
        btnExcluir.addActionListener(e -> excluirPagamento());
        btnLimpar.addActionListener(e -> limparCampos());
        campoConsulta.addActionListener(e -> atualizarLabelTotal());
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !atualizandoTabela && tabela.getSelectedRow() >= 0) {
                preencherCampos();
            }
        });
    }

    private void carregarConsultas() {
        try {
            ConsultaDTO selecionada = (ConsultaDTO) campoConsulta.getSelectedItem();
            int codigoAnterior = selecionada == null ? -1 : selecionada.getCodigo();
            List<ConsultaDTO> consultas = consultaController.listarConsultas();
            campoConsulta.removeAllItems();
            for (ConsultaDTO c : consultas) campoConsulta.addItem(c);
            selecionarConsulta(codigoAnterior);
        } catch (SQLException e) {
            erro("Erro ao carregar consultas: " + e.getMessage());
        }
    }

    private void selecionarConsulta(int codigo) {
        campoConsulta.setSelectedIndex(-1);
        for (int i = 0; i < campoConsulta.getItemCount(); i++) {
            ConsultaDTO c = campoConsulta.getItemAt(i);
            if (c.getCodigo() == codigo) {
                campoConsulta.setSelectedIndex(i);
                break;
            }
        }
        atualizarLabelTotal();
    }

    private void atualizarLabelTotal() {
        ConsultaDTO c = (ConsultaDTO) campoConsulta.getSelectedItem();
        if (c == null) {
            labelTotal.setText("Total do atendimento: selecione uma consulta");
            return;
        }
        try {
            BigDecimal total = controller.calcularTotalAtendimento(c.getCodigo());
            labelTotal.setText("Total do atendimento (consulta + procedimentos): R$ "
                    + total.toPlainString());
        } catch (SQLException | IllegalArgumentException e) {
            labelTotal.setText("Total indisponivel: " + e.getMessage());
        }
    }

    private void usarTotalAtendimento() {
        ConsultaDTO c = (ConsultaDTO) campoConsulta.getSelectedItem();
        if (c == null) {
            erro("Selecione uma consulta antes de calcular o total.");
            return;
        }
        try {
            BigDecimal total = controller.calcularTotalAtendimento(c.getCodigo());
            campoValor.setText(total.toPlainString());
            atualizarLabelTotal();
        } catch (SQLException | IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    private void atualizarTabela(List<PagamentoDTO> pagamentos) {
        atualizandoTabela = true;
        try {
            tabela.clearSelection();
            modelo.setRowCount(0);
            for (PagamentoDTO p : pagamentos) {
                modelo.addRow(new Object[]{p.getCodigo(), p.getCodigoConsulta(),
                        p.getDataPagamento(), p.getFormaPagamento(), p.getValor()});
            }
        } finally {
            atualizandoTabela = false;
        }
    }

    private void listarPagamentos() {
        try {
            List<PagamentoDTO> pagamentos = controller.listarPagamentos();
            atualizarTabela(pagamentos);
            limparCampos();
        } catch (SQLException e) {
            erro("Erro ao listar pagamentos: " + e.getMessage());
        }
    }

    private void buscarPagamento() {
        try {
            int codigo = Integer.parseInt(campoBusca.getText().trim());
            PagamentoDTO p = controller.buscarPorCodigo(codigo);
            atualizarTabela(p == null ? List.of() : List.of(p));
            limparCampos();
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Pagamento nao encontrado.");
            } else {
                tabela.setRowSelectionInterval(0, 0);
            }
        } catch (NumberFormatException e) {
            erro("Informe um codigo inteiro valido.");
        } catch (SQLException | IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    private PagamentoDTO lerFormulario(int codigo) {
        ConsultaDTO consulta = (ConsultaDTO) campoConsulta.getSelectedItem();
        if (consulta == null) throw new IllegalArgumentException("Selecione uma consulta.");
        Object formaSelecionada = campoForma.getSelectedItem();
        String forma = formaSelecionada == null ? "" : formaSelecionada.toString().trim();
        return new PagamentoDTO(
                codigo,
                LocalDate.parse(campoData.getText().trim()),
                new BigDecimal(campoValor.getText().trim().replace(",", ".")),
                forma,
                consulta.getCodigo()
        );
    }

    private void cadastrarPagamento() {
        if (tabela.getSelectedRow() >= 0) {
            erro("Clique em Limpar Campos antes de cadastrar.");
            return;
        }
        try {
            int codigo = Integer.parseInt(campoCodigo.getText().trim());
            controller.cadastrarPagamento(lerFormulario(codigo));
            JOptionPane.showMessageDialog(this, "Pagamento cadastrado com sucesso!");
            listarPagamentos();
        } catch (NumberFormatException e) {
            erro("Codigo ou valor invalido.");
        } catch (DateTimeParseException e) {
            erro("Data invalida. Use AAAA-MM-DD.");
        } catch (SQLException e) {
            erroSql(e);
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    private void atualizarPagamento() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            erro("Selecione um pagamento para atualizar.");
            return;
        }
        try {
            int codigoOriginal = Integer.parseInt(tabela.getValueAt(linha, 0).toString());
            boolean atualizado = controller.atualizarPagamento(lerFormulario(codigoOriginal));
            if (atualizado) {
                JOptionPane.showMessageDialog(this, "Pagamento atualizado com sucesso!");
                listarPagamentos();
            } else {
                erro("Pagamento nao encontrado.");
            }
        } catch (NumberFormatException e) {
            erro("Codigo ou valor invalido.");
        } catch (DateTimeParseException e) {
            erro("Data invalida. Use AAAA-MM-DD.");
        } catch (SQLException e) {
            erroSql(e);
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    private void excluirPagamento() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            erro("Selecione um pagamento para excluir.");
            return;
        }
        int codigo = Integer.parseInt(tabela.getValueAt(linha, 0).toString());
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o pagamento " + codigo + "?",
                "Confirmar Exclusao", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (resposta != JOptionPane.YES_OPTION) return;
        try {
            boolean excluido = controller.excluirPagamento(codigo);
            if (excluido) {
                JOptionPane.showMessageDialog(this, "Pagamento excluido com sucesso!");
                listarPagamentos();
            } else {
                erro("Pagamento nao encontrado.");
            }
        } catch (SQLException e) {
            erroSql(e);
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    private void preencherCampos() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) return;
        campoCodigo.setText(valor(linha, 0));
        selecionarConsulta(Integer.parseInt(valor(linha, 1)));
        campoData.setText(valor(linha, 2));
        campoForma.setSelectedItem(valor(linha, 3));
        campoValor.setText(valor(linha, 4));
        campoCodigo.setEditable(false);
    }

    private String valor(int linha, int coluna) {
        Object dado = tabela.getValueAt(linha, coluna);
        return dado == null ? "" : dado.toString();
    }

    private void limparCampos() {
        tabela.clearSelection();
        campoCodigo.setText("");
        campoData.setText("");
        campoValor.setText("");
        campoForma.setSelectedIndex(-1);
        campoConsulta.setSelectedIndex(-1);
        campoCodigo.setEditable(true);
        labelTotal.setText("Total do atendimento: selecione uma consulta");
    }

    private void erroSql(SQLException e) {
        String state = e.getSQLState();
        if (state != null && state.startsWith("23")) {
            erro("Conflito com chave unica ou relacionamento do banco. "
                    + "Verifique se a consulta ja possui pagamento e se os codigos existem.");
        } else {
            erro("Erro no MySQL: " + e.getMessage());
        }
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
}