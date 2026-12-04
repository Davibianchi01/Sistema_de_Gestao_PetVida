package br.com.petvida.view;

import br.com.petvida.controller.TutorController;
import br.com.petvida.dto.TutorDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TutorView extends JFrame {

    // CONTROLADOR
    private final TutorController controller =
            new TutorController();

    // CAMPOS DO FORMULARIO
    private final JTextField campoBusca = new JTextField(16);
    private final JTextField campoCpf = new JTextField();
    private final JTextField campoNome = new JTextField();
    private final JTextField campoTelefone = new JTextField();
    private final JTextField campoEndereco = new JTextField();

    // TABELA DE TUTORES
    private final DefaultTableModel modeloTabela =
            new DefaultTableModel(
                    new Object[]{
                            "CPF", "Nome", "Telefone", "Endereco"
                    }, 0) {

                @Override
                public boolean isCellEditable(int linha, int coluna) {
                    return false;
                }
            };

    private final JTable tabelaTutores =
            new JTable(modeloTabela);

    // CONSTRUTOR
    public TutorView() {

        setTitle("PetVida - Gerenciamento de Tutores");
        setSize(950, 600);
        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
        listarTutores();
    }

    // INICIAR INTERFACE
    private void iniciarComponentes() {

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));

        setContentPane(principal);

        // TITULO
        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE TUTORES",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        // PAINEL DE BUSCA
        JPanel painelBusca = new JPanel(new FlowLayout(
                FlowLayout.LEFT
        ));

        JButton botaoBuscar = new JButton("Buscar");
        JButton botaoListar = new JButton("Listar Todos");

        painelBusca.add(new JLabel("Buscar por CPF:"));
        painelBusca.add(campoBusca);
        painelBusca.add(botaoBuscar);
        painelBusca.add(botaoListar);

        JPanel painelSuperior = new JPanel(
                new BorderLayout(5, 10)
        );

        painelSuperior.add(titulo, BorderLayout.NORTH);
        painelSuperior.add(painelBusca, BorderLayout.SOUTH);

        principal.add(painelSuperior, BorderLayout.NORTH);

        // TABELA
        tabelaTutores.setRowHeight(28);
        tabelaTutores.setAutoCreateRowSorter(true);
        tabelaTutores.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane rolagem = new JScrollPane(tabelaTutores);

        principal.add(rolagem, BorderLayout.CENTER);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(
                2, 4, 10, 5
        ));

        formulario.add(new JLabel("CPF:"));
        formulario.add(new JLabel("Nome:"));
        formulario.add(new JLabel("Telefone:"));
        formulario.add(new JLabel("Endereco:"));

        formulario.add(campoCpf);
        formulario.add(campoNome);
        formulario.add(campoTelefone);
        formulario.add(campoEndereco);

        // BOTOES DO CRUD
        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoAtualizar = new JButton("Atualizar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoLimpar = new JButton("Limpar");

        JPanel painelBotoes = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 15, 10
        ));

        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoAtualizar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoLimpar);

        JPanel painelInferior = new JPanel(
                new BorderLayout(5, 10)
        );

        painelInferior.setBorder(
                BorderFactory.createTitledBorder(
                        "Dados do Tutor"
                )
        );

        painelInferior.add(formulario, BorderLayout.CENTER);
        painelInferior.add(painelBotoes, BorderLayout.SOUTH);

        principal.add(painelInferior, BorderLayout.SOUTH);

        // EVENTOS
        botaoBuscar.addActionListener(e -> buscarTutor());
        botaoListar.addActionListener(e -> listarTutores());

        botaoCadastrar.addActionListener(e -> cadastrarTutor());
        botaoAtualizar.addActionListener(e -> atualizarTutor());
        botaoExcluir.addActionListener(e -> excluirTutor());
        botaoLimpar.addActionListener(e -> limparCampos());

        // SELECIONAR TUTOR NA TABELA
        tabelaTutores.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && tabelaTutores.getSelectedRow() >= 0) {

                        preencherCampos();
                    }
                });
    }

    // ADICIONAR TUTOR NA TABELA
    private void adicionarLinha(TutorDTO tutor) {

        modeloTabela.addRow(new Object[]{
                tutor.getCpf(),
                tutor.getNome(),
                tutor.getTelefone(),
                tutor.getEndereco()
        });
    }

    // LISTAR TODOS OS TUTORES
    private void listarTutores() {

        try {

            List<TutorDTO> tutores =
                    controller.listarTutores();

            modeloTabela.setRowCount(0);
            limparCampos();

            for (TutorDTO tutor : tutores) {
                adicionarLinha(tutor);
            }

        } catch (SQLException e) {
            mostrarErro("Erro ao listar tutores: " + e.getMessage());
        }
    }

    // BUSCAR TUTOR
    private void buscarTutor() {

        String cpf = campoBusca.getText().trim();

        try {

            TutorDTO tutor = controller.buscarPorCpf(cpf);

            modeloTabela.setRowCount(0);
            limparCampos();

            if (tutor != null) {

                adicionarLinha(tutor);

                tabelaTutores.setRowSelectionInterval(0, 0);

            } else {

                JOptionPane.showMessageDialog(
                        this, "Tutor nao encontrado."
                );
            }

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // CADASTRAR NOVO TUTOR
    private void cadastrarTutor() {

        if (tabelaTutores.getSelectedRow() >= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Clique em Limpar para cadastrar um novo tutor."
            );
            return;
        }

        try {

            TutorDTO tutor = new TutorDTO(
                    campoCpf.getText().trim(),
                    campoNome.getText().trim(),
                    campoTelefone.getText().trim(),
                    campoEndereco.getText().trim()
            );

            controller.cadastrarTutor(tutor);

            JOptionPane.showMessageDialog(
                    this, "Tutor cadastrado com sucesso!"
            );

            listarTutores();

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro("Erro ao cadastrar: " + e.getMessage());
        }
    }

    // ATUALIZAR TUTOR
    private void atualizarTutor() {

        int linha = tabelaTutores.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um tutor na tabela para atualizar."
            );
            return;
        }

        try {

            TutorDTO tutor = new TutorDTO(
                    campoCpf.getText().trim(),
                    campoNome.getText().trim(),
                    campoTelefone.getText().trim(),
                    campoEndereco.getText().trim()
            );

            boolean atualizado = controller.atualizarTutor(tutor);

            if (atualizado) {

                JOptionPane.showMessageDialog(
                        this, "Tutor atualizado com sucesso!"
                );

                listarTutores();

            } else {
                JOptionPane.showMessageDialog(
                        this, "Tutor nao encontrado no banco."
                );
            }

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro("Erro ao atualizar: " + e.getMessage());
        }
    }

    // EXCLUIR TUTOR
    private void excluirTutor() {

        int linha = tabelaTutores.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um tutor para excluir."
            );
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir o tutor selecionado?",
                "Confirmar Exclusao",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            String cpf = campoCpf.getText().trim();

            boolean excluido = controller.excluirTutor(cpf);

            if (excluido) {

                JOptionPane.showMessageDialog(
                        this, "Tutor excluido com sucesso!"
                );

                listarTutores();

            } else {
                JOptionPane.showMessageDialog(
                        this, "Tutor nao encontrado."
                );
            }

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro("Erro ao excluir: " + e.getMessage());
        }
    }

    // PREENCHER CAMPOS AO SELECIONAR TUTOR
    private void preencherCampos() {

        int linhaVisual = tabelaTutores.getSelectedRow();

        if (linhaVisual < 0) {
            return;
        }

        int linha = tabelaTutores.convertRowIndexToModel(
                linhaVisual
        );

        campoCpf.setText(valorCelula(linha, 0));
        campoNome.setText(valorCelula(linha, 1));
        campoTelefone.setText(valorCelula(linha, 2));
        campoEndereco.setText(valorCelula(linha, 3));

        // CPF nao pode ser alterado na atualizacao
        campoCpf.setEditable(false);
    }

    // LER VALOR DA TABELA
    private String valorCelula(int linha, int coluna) {

        Object valor = modeloTabela.getValueAt(linha, coluna);

        return valor == null ? "" : valor.toString();
    }

    // LIMPAR FORMULARIO
    private void limparCampos() {

        tabelaTutores.clearSelection();

        campoCpf.setText("");
        campoNome.setText("");
        campoTelefone.setText("");
        campoEndereco.setText("");

        campoCpf.setEditable(true);
    }

    // EXIBIR ERROS
    private void mostrarErro(String mensagem) {

        JOptionPane.showMessageDialog(
                this,
                mensagem,
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }
}