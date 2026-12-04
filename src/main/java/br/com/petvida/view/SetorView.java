package br.com.petvida.view;

import br.com.petvida.controller.SetorController;
import br.com.petvida.dto.SetorDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class SetorView extends JFrame {

    private final SetorController controller =
            new SetorController();

    private final JTextField campoBusca =
            new JTextField(12);

    private final JTextField campoCodigo =
            new JTextField();

    private final JTextField campoNome =
            new JTextField();

    private final DefaultTableModel modelo =
            new DefaultTableModel(
                    new Object[]{"Codigo", "Nome"}, 0) {

                @Override
                public boolean isCellEditable(int l, int c) {
                    return false;
                }
            };

    private final JTable tabela = new JTable(modelo);

    public SetorView() {

        setTitle("PetVida - Gerenciamento de Setores");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        iniciarComponentes();
        listarSetores();
    }

    private void iniciarComponentes() {

        JPanel principal = new JPanel(
                new BorderLayout(10, 10)
        );

        principal.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        setContentPane(principal);

        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE SETORES",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font(
                "Arial", Font.BOLD, 22
        ));

        JPanel busca = new JPanel(new FlowLayout());

        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");

        busca.add(new JLabel("Codigo:"));
        busca.add(campoBusca);
        busca.add(btnBuscar);
        busca.add(btnListar);

        JPanel superior = new JPanel(
                new BorderLayout()
        );

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(busca, BorderLayout.SOUTH);

        principal.add(superior, BorderLayout.NORTH);

        tabela.setRowHeight(28);
        tabela.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        principal.add(
                new JScrollPane(tabela),
                BorderLayout.CENTER
        );

        JPanel formulario = new JPanel(
                new GridLayout(2, 2, 10, 8)
        );

        formulario.add(new JLabel("Codigo:"));
        formulario.add(new JLabel("Nome do Setor:"));

        formulario.add(campoCodigo);
        formulario.add(campoNome);

        JButton btnCadastrar =
                new JButton("Cadastrar");

        JButton btnAtualizar =
                new JButton("Atualizar");

        JButton btnExcluir =
                new JButton("Excluir");

        JButton btnLimpar =
                new JButton("Limpar");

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
                        "Dados do Setor"
                )
        );

        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);

        principal.add(inferior, BorderLayout.SOUTH);

        // EVENTOS
        btnBuscar.addActionListener(e -> buscarSetor());
        btnListar.addActionListener(e -> listarSetores());

        btnCadastrar.addActionListener(
                e -> cadastrarSetor()
        );

        btnAtualizar.addActionListener(
                e -> atualizarSetor()
        );

        btnExcluir.addActionListener(
                e -> excluirSetor()
        );

        btnLimpar.addActionListener(
                e -> limparCampos()
        );

        tabela.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && tabela.getSelectedRow() >= 0) {

                        int linha = tabela.getSelectedRow();

                        campoCodigo.setText(
                                tabela.getValueAt(linha, 0).toString()
                        );

                        campoNome.setText(
                                tabela.getValueAt(linha, 1).toString()
                        );

                        campoCodigo.setEditable(false);
                    }
                });
    }

    private void listarSetores() {

        try {

            List<SetorDTO> setores =
                    controller.listarSetores();

            limparCampos();
            modelo.setRowCount(0);

            for (SetorDTO setor : setores) {

                modelo.addRow(new Object[]{
                        setor.getCodigo(),
                        setor.getNome()
                });
            }

        } catch (SQLException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void buscarSetor() {

        try {

            int codigo = Integer.parseInt(
                    campoBusca.getText().trim()
            );

            SetorDTO setor =
                    controller.buscarPorCodigo(codigo);

            limparCampos();
            modelo.setRowCount(0);

            if (setor != null) {

                modelo.addRow(new Object[]{
                        setor.getCodigo(),
                        setor.getNome()
                });

                tabela.setRowSelectionInterval(0, 0);

            } else {
                JOptionPane.showMessageDialog(
                        this, "Setor nao encontrado."
                );
            }

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void cadastrarSetor() {

        if (tabela.getSelectedRow() >= 0) {
            mostrarErro("Clique em Limpar para novo cadastro.");
            return;
        }

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim()
            );

            SetorDTO setor = new SetorDTO(
                    codigo,
                    campoNome.getText().trim()
            );

            controller.cadastrarSetor(setor);

            JOptionPane.showMessageDialog(
                    this, "Setor cadastrado com sucesso!"
            );

            listarSetores();

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void atualizarSetor() {

        if (tabela.getSelectedRow() < 0) {
            mostrarErro("Selecione um setor.");
            return;
        }

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim()
            );

            SetorDTO setor = new SetorDTO(
                    codigo,
                    campoNome.getText().trim()
            );

            if (controller.atualizarSetor(setor)) {

                JOptionPane.showMessageDialog(
                        this, "Setor atualizado!"
                );

                listarSetores();

            } else {
                mostrarErro("Setor nao encontrado.");
            }

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void excluirSetor() {

        if (tabela.getSelectedRow() < 0) {
            mostrarErro("Selecione um setor.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este setor?",
                "Confirmar Exclusao",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim()
            );

            if (controller.excluirSetor(codigo)) {

                JOptionPane.showMessageDialog(
                        this, "Setor excluido!"
                );

                listarSetores();

            } else {
                mostrarErro("Setor nao encontrado.");
            }

        } catch (SQLException e) {
            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {
                mostrarErro(
                        "Setor possui registros vinculados."
                );
            } else {
                mostrarErro(e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void limparCampos() {

        tabela.clearSelection();

        campoCodigo.setText("");
        campoNome.setText("");

        campoCodigo.setEditable(true);
    }

    private void mostrarErro(String mensagem) {

        JOptionPane.showMessageDialog(
                this,
                mensagem,
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }
}