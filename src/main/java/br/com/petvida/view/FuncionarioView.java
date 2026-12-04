package br.com.petvida.view;

import br.com.petvida.controller.FuncionarioController;
import br.com.petvida.controller.SetorController;
import br.com.petvida.controller.CargoController;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.SwingConstants;
import java.text.NumberFormat;
import java.util.Locale;
import java.math.BigDecimal;
import br.com.petvida.dto.FuncionarioDTO;
import br.com.petvida.dto.SetorDTO;
import br.com.petvida.dto.CargoDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioView extends JFrame {

    private final FuncionarioController controller =
            new FuncionarioController();

    private final SetorController setorController =
            new SetorController();

    private final CargoController cargoController =
            new CargoController();

    private final JTextField busca = new JTextField(12);
    private final JTextField codigo = new JTextField();
    private final JTextField nome = new JTextField();
    private final JTextField cpf = new JTextField();
    private final JTextField telefone = new JTextField();
    private final JTextField endereco = new JTextField();
    private final JTextField salario = new JTextField();

    private final JComboBox<CargoDTO> campoCargo =
            new JComboBox<>();

    private final JComboBox<SetorDTO> setor =
            new JComboBox<>();

    private final DefaultTableModel modelo =
            new DefaultTableModel(
                    new Object[]{
                            "Código", "Nome", "CPF", "Telefone",
                            "Cargo", "Salário", "Setor", "Endereço"
                    }, 0) {

                @Override
                public boolean isCellEditable(int l, int c) {
                    return false;
                }
            };

    private final JTable tabela = new JTable(modelo);

    public FuncionarioView() {

        setTitle("PetVida - Gerenciamento de Funcionários");
        setSize(1150, 680);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
        configurarColunaSalario();
        carregarSetores();
        carregarCargos();
        listarFuncionarios();
    }

    // INICIAR COMPONENTES
    private void iniciarComponentes() {

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(principal);

        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE FUNCIONÁRIOS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel painelBusca = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnSetores = new JButton("Atualizar Setores");
        JButton btnCargos = new JButton("Atualizar Cargos");

        painelBusca.add(new JLabel("Código:"));
        painelBusca.add(busca);
        painelBusca.add(btnBuscar);
        painelBusca.add(btnListar);
        painelBusca.add(btnSetores);
        painelBusca.add(btnCargos);

        JPanel superior = new JPanel(new BorderLayout());

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(painelBusca, BorderLayout.SOUTH);

        principal.add(superior, BorderLayout.NORTH);

        tabela.setRowHeight(28);

        tabela.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        principal.add(
                new JScrollPane(tabela),
                BorderLayout.CENTER
        );

        // EXIBIR NOME DO SETOR
        setor.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor,
                    int indice, boolean selecionado,
                    boolean foco) {

                super.getListCellRendererComponent(
                        lista, valor, indice,
                        selecionado, foco
                );

                if (valor instanceof SetorDTO s) {
                    setText(s.getCodigo() + " - " + s.getNome());
                } else {
                    setText("Selecione um setor");
                }

                return this;
            }
        });

        // EXIBIR NOME DO CARGO
        campoCargo.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor,
                    int indice, boolean selecionado,
                    boolean foco) {

                super.getListCellRendererComponent(
                        lista, valor, indice,
                        selecionado, foco
                );

                if (valor instanceof CargoDTO c) {
                    setText(c.getNome());
                } else {
                    setText("Selecione um cargo");
                }

                return this;
            }
        });

        // FORMULÁRIO
        JPanel formulario = new JPanel(
                new GridLayout(5, 4, 10, 10)
        );

        formulario.add(new JLabel("Código:"));
        formulario.add(codigo);

        formulario.add(new JLabel("Nome:"));
        formulario.add(nome);

        formulario.add(new JLabel("CPF:"));
        formulario.add(cpf);

        formulario.add(new JLabel("Telefone:"));
        formulario.add(telefone);

        formulario.add(new JLabel("Endereço:"));
        formulario.add(endereco);

        formulario.add(new JLabel("Cargo:"));
        formulario.add(campoCargo);

        formulario.add(new JLabel("Salário:"));
        formulario.add(salario);

        formulario.add(new JLabel("Setor:"));
        formulario.add(setor);

        formulario.add(new JLabel(""));
        formulario.add(new JLabel(""));
        formulario.add(new JLabel(""));
        formulario.add(new JLabel(""));

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");

        JPanel botoes = new JPanel(new FlowLayout());

        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel inferior = new JPanel(
                new BorderLayout(5, 10)
        );

        inferior.setBorder(
                BorderFactory.createTitledBorder(
                        "Dados do Funcionário"
                )
        );

        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);

        principal.add(inferior, BorderLayout.SOUTH);

        // EVENTOS
        btnBuscar.addActionListener(
                e -> buscarFuncionario()
        );

        btnListar.addActionListener(
                e -> listarFuncionarios()
        );

        btnSetores.addActionListener(
                e -> carregarSetores()
        );

        btnCargos.addActionListener(
                e -> carregarCargos()
        );

        btnCadastrar.addActionListener(
                e -> cadastrarFuncionario()
        );

        btnAtualizar.addActionListener(
                e -> atualizarFuncionario()
        );

        btnExcluir.addActionListener(
                e -> excluirFuncionario()
        );

        btnLimpar.addActionListener(
                e -> limpar()
        );

        tabela.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting() &&
                            tabela.getSelectedRow() >= 0) {

                        preencherCampos();
                    }
                });
    }

    // FORMATAR A COLUNA SALÁRIO EM REAIS (R$)
    private void configurarColunaSalario() {

        NumberFormat formatoMoeda =
                NumberFormat.getCurrencyInstance(
                        Locale.forLanguageTag("pt-BR")
                );

        DefaultTableCellRenderer renderizador =
                new DefaultTableCellRenderer() {

                    @Override
                    protected void setValue(Object valor) {

                        if (valor == null || valor.toString().isBlank()) {
                            super.setValue("");
                            return;
                        }

                        try {
                            BigDecimal salario;

                            if (valor instanceof BigDecimal) {
                                salario = (BigDecimal) valor;
                            } else {
                                salario = new BigDecimal(
                                        valor.toString().trim()
                                );
                            }

                            super.setValue(
                                    formatoMoeda.format(salario)
                            );

                        } catch (NumberFormatException e) {
                            super.setValue(valor);
                        }
                    }
                };

        // CENTRALIZAR OS VALORES NA TABELA
        renderizador.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        // COLUNA 5 = SALÁRIO
        tabela.getColumnModel()
                .getColumn(5)
                .setCellRenderer(renderizador);
    }

    // CARREGAR SETORES
    private void carregarSetores() {

        try {

            SetorDTO anterior =
                    (SetorDTO) setor.getSelectedItem();

            int codigoAnterior =
                    anterior == null ? -1 : anterior.getCodigo();

            List<SetorDTO> setores =
                    setorController.listarSetores();

            setor.removeAllItems();

            for (SetorDTO s : setores) {
                setor.addItem(s);
            }

            selecionarSetor(codigoAnterior);

        } catch (SQLException e) {
            erro(e.getMessage());
        }
    }

    // SELECIONAR SETOR
    private void selecionarSetor(int codigoSetor) {

        setor.setSelectedIndex(-1);

        for (int i = 0; i < setor.getItemCount(); i++) {

            SetorDTO s = setor.getItemAt(i);

            if (s.getCodigo() == codigoSetor) {

                setor.setSelectedIndex(i);
                return;
            }
        }
    }

    // CARREGAR CARGOS CADASTRADOS NO MYSQL
    private void carregarCargos() {

        try {

            CargoDTO anterior =
                    (CargoDTO) campoCargo.getSelectedItem();

            String nomeAnterior =
                    anterior == null ? null : anterior.getNome();

            List<CargoDTO> cargos =
                    cargoController.listarCargos();

            campoCargo.removeAllItems();

            for (CargoDTO cargo : cargos) {
                campoCargo.addItem(cargo);
            }

            selecionarCargoPorNome(nomeAnterior);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar cargos: " + e.getMessage(),
                    "Erro de conexão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // SELECIONAR CARGO PELO NOME
    private void selecionarCargoPorNome(String nome) {

        campoCargo.setSelectedIndex(-1);

        if (nome == null) {
            return;
        }

        for (int i = 0; i < campoCargo.getItemCount(); i++) {

            CargoDTO cargo = campoCargo.getItemAt(i);

            if (cargo.getNome().equalsIgnoreCase(nome.trim())) {

                campoCargo.setSelectedIndex(i);
                return;
            }
        }
    }

    // OBTER CARGO ESCOLHIDO
    private CargoDTO obterCargoSelecionado() {

        CargoDTO cargo =
                (CargoDTO) campoCargo.getSelectedItem();

        if (cargo == null) {

            throw new IllegalArgumentException(
                    "Selecione um cargo cadastrado."
            );
        }

        return cargo;
    }

    // CONVERTER DTO EM LINHA
    private void adicionarLinha(FuncionarioDTO f) {

        modelo.addRow(new Object[]{
                f.getCodigo(),
                f.getNome(),
                f.getCpf(),
                f.getTelefone(),
                f.getCargo(),
                f.getSalario(),
                f.getCodigoSetor(),
                f.getEndereco()
        });
    }

    // LISTAR FUNCIONÁRIOS
    private void listarFuncionarios() {

        try {

            List<FuncionarioDTO> funcionarios =
                    controller.listarFuncionarios();

            modelo.setRowCount(0);
            limpar();

            for (FuncionarioDTO f : funcionarios) {

                adicionarLinha(f);
            }

        } catch (SQLException e) {
            erro(e.getMessage());
        }
    }

    // BUSCAR FUNCIONÁRIO
    private void buscarFuncionario() {

        try {

            int cod = Integer.parseInt(
                    busca.getText().trim()
            );

            FuncionarioDTO f =
                    controller.buscarPorCodigo(cod);

            modelo.setRowCount(0);
            limpar();

            if (f != null) {

                adicionarLinha(f);
                tabela.setRowSelectionInterval(0, 0);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Funcionário não encontrado."
                );
            }

        } catch (SQLException | IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    // LER FORMULÁRIO
    private FuncionarioDTO lerFormulario(int cod) {

        SetorDTO selecionado =
                (SetorDTO) setor.getSelectedItem();

        if (selecionado == null) {

            throw new IllegalArgumentException(
                    "Selecione um setor."
            );
        }

        // OBTER CARGO SELECIONADO
        CargoDTO cargoSelecionado =
                obterCargoSelecionado();

        String telefoneTexto =
                telefone.getText().trim();

        BigDecimal valorSalario = new BigDecimal(
                salario.getText().trim().replace(",", ".")
        );

        FuncionarioDTO funcionario = new FuncionarioDTO(
                cod,
                nome.getText().trim(),
                cpf.getText().trim(),
                telefoneTexto.isEmpty() ? null : telefoneTexto,
                cargoSelecionado.getNome(),
                valorSalario,
                selecionado.getCodigo()
        );

        // DEFINIR CÓDIGO DO CARGO
        funcionario.setCodigoCargo(
                cargoSelecionado.getCodigo()
        );

        // Preservar e permitir alterar o endereço do funcionário.
        String enderecoTexto = endereco.getText().trim();
        funcionario.setEndereco(
                enderecoTexto.isEmpty() ? null : enderecoTexto
        );

        return funcionario;
    }

    // CADASTRAR FUNCIONÁRIO
    private void cadastrarFuncionario() {

        if (tabela.getSelectedRow() >= 0) {

            erro("Clique em Limpar antes de cadastrar.");
            return;
        }

        try {

            int cod = Integer.parseInt(
                    codigo.getText().trim()
            );

            controller.cadastrarFuncionario(
                    lerFormulario(cod)
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Funcionário cadastrado!"
            );

            listarFuncionarios();

        } catch (SQLException | IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    // ATUALIZAR FUNCIONÁRIO
    private void atualizarFuncionario() {

        if (tabela.getSelectedRow() < 0) {

            erro("Selecione um funcionário.");
            return;
        }

        try {

            int cod = Integer.parseInt(
                    codigo.getText().trim()
            );

            boolean atualizado =
                    controller.atualizarFuncionario(
                            lerFormulario(cod)
                    );

            if (atualizado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Funcionário atualizado!"
                );

                listarFuncionarios();

            } else {

                erro("Funcionário não encontrado.");
            }

        } catch (SQLException | IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    // EXCLUIR FUNCIONÁRIO
    private void excluirFuncionario() {

        if (tabela.getSelectedRow() < 0) {

            erro("Selecione um funcionário.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja excluir este funcionário?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int cod = Integer.parseInt(
                    codigo.getText().trim()
            );

            if (controller.excluirFuncionario(cod)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Funcionário excluído!"
                );

                listarFuncionarios();

            } else {

                erro("Funcionário não encontrado.");
            }

        } catch (SQLException e) {

            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {

                erro(
                        "Não foi possível excluir. " +
                                "Existem registros vinculados."
                );

            } else {

                erro(e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    // PREENCHER CAMPOS
    private void preencherCampos() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            return;
        }

        codigo.setText(valor(linha, 0));
        nome.setText(valor(linha, 1));
        cpf.setText(valor(linha, 2));
        telefone.setText(valor(linha, 3));
        endereco.setText(valor(linha, 7));

        // SELECIONAR CARGO NO COMBOBOX
        selecionarCargoPorNome(
                valor(linha, 4)
        );

        salario.setText(valor(linha, 5));

        selecionarSetor(Integer.parseInt(
                valor(linha, 6)
        ));

        codigo.setEditable(false);
    }

    // OBTER VALOR DA TABELA
    private String valor(int linha, int coluna) {

        Object objeto = tabela.getValueAt(
                linha, coluna
        );

        return objeto == null ? "" : objeto.toString();
    }

    // LIMPAR FORMULÁRIO
    private void limpar() {

        tabela.clearSelection();

        codigo.setText("");
        nome.setText("");
        cpf.setText("");
        telefone.setText("");
        endereco.setText("");
        salario.setText("");

        campoCargo.setSelectedIndex(-1);
        setor.setSelectedIndex(-1);

        codigo.setEditable(true);
    }

    // EXIBIR ERROS
    private void erro(String mensagem) {

        JOptionPane.showMessageDialog(
                this,
                mensagem,
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }
}