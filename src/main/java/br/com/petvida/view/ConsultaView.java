package br.com.petvida.view;

import br.com.petvida.bo.ConsultaBO;
import br.com.petvida.controller.AnimalController;
import br.com.petvida.controller.ConsultaController;
import br.com.petvida.controller.FuncionarioController;
import br.com.petvida.dto.AnimalDTO;
import br.com.petvida.dto.ConsultaDTO;
import br.com.petvida.dto.FuncionarioDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ConsultaView extends JFrame {

    // CONTROLADORES
    private final ConsultaController controller =
            new ConsultaController();

    private final AnimalController animalController =
            new AnimalController();

    private final FuncionarioController funcionarioController =
            new FuncionarioController();

    // CAMPOS
    private final JTextField campoBusca = new JTextField(12);
    private final JTextField campoCodigo = new JTextField();
    private final JTextField campoData = new JTextField();
    private final JTextField campoHorario = new JTextField();
    private final JTextField campoDiagnostico = new JTextField();
    private final JTextField campoValor = new JTextField();

    private final JComboBox<AnimalDTO> campoAnimal =
            new JComboBox<>();

    private final JComboBox<FuncionarioDTO> campoVeterinario =
            new JComboBox<>();

    // TABELA
    private final DefaultTableModel modelo =
            new DefaultTableModel(
                    new Object[]{
                            "Codigo", "Data", "Horario",
                            "Cod. Animal", "Cod. Veterinario",
                            "Diagnostico", "Valor"
                    }, 0) {

                @Override
                public boolean isCellEditable(int l, int c) {
                    return false;
                }
            };

    private final JTable tabela = new JTable(modelo);

    // CONSTRUTOR
    public ConsultaView() {

        setTitle("PetVida - Gerenciamento de Consultas");
        setSize(1150, 680);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
        carregarCombos();
        listarConsultas();
    }

    // INICIAR INTERFACE
    private void iniciarComponentes() {

        JPanel principal = new JPanel(
                new BorderLayout(10, 10)
        );

        principal.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        setContentPane(principal);

        // TITULO
        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE CONSULTAS",
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        JPanel busca = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnRecarregar =
                new JButton("Atualizar Cadastros");

        busca.add(new JLabel("Codigo:"));
        busca.add(campoBusca);
        busca.add(btnBuscar);
        busca.add(btnListar);
        busca.add(btnRecarregar);

        JPanel superior = new JPanel(
                new BorderLayout(5, 10)
        );

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(busca, BorderLayout.SOUTH);

        principal.add(superior, BorderLayout.NORTH);

        // CONFIGURAR TABELA
        tabela.setRowHeight(28);
        tabela.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        // Sem ordenacao automatica para evitar
        // conflitos durante a atualizacao das linhas.
        tabela.setAutoCreateRowSorter(false);

        principal.add(
                new JScrollPane(tabela),
                BorderLayout.CENTER
        );

        // EXIBIR NOME E CODIGO DO ANIMAL
        campoAnimal.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor,
                    int indice, boolean selecionado,
                    boolean foco) {

                super.getListCellRendererComponent(
                        lista, valor, indice,
                        selecionado, foco
                );

                if (valor instanceof AnimalDTO a) {
                    setText(
                            a.getCodigo() + " - " + a.getNome()
                    );
                } else {
                    setText("Selecione um animal");
                }

                return this;
            }
        });

        // EXIBIR VETERINARIO
        campoVeterinario.setRenderer(
                new DefaultListCellRenderer() {

                    @Override
                    public Component getListCellRendererComponent(
                            JList<?> lista, Object valor,
                            int indice, boolean selecionado,
                            boolean foco) {

                        super.getListCellRendererComponent(
                                lista, valor, indice,
                                selecionado, foco
                        );

                        if (valor instanceof FuncionarioDTO f) {
                            setText(
                                    f.getCodigo() + " - " +
                                            f.getNome() + " (" +
                                            f.getCargo() + ")"
                            );
                        } else {
                            setText("Selecione um veterinario");
                        }

                        return this;
                    }
                }
        );

        // FORMULARIO
        JPanel formulario = new JPanel(
                new GridLayout(4, 4, 10, 10)
        );

        formulario.add(new JLabel("Codigo:"));
        formulario.add(campoCodigo);

        formulario.add(new JLabel("Data (AAAA-MM-DD):"));
        formulario.add(campoData);

        formulario.add(new JLabel("Horario (HH:MM):"));
        formulario.add(campoHorario);

        formulario.add(new JLabel("Animal:"));
        formulario.add(campoAnimal);

        formulario.add(new JLabel("Veterinario:"));
        formulario.add(campoVeterinario);

        formulario.add(new JLabel("Valor (R$):"));
        formulario.add(campoValor);

        formulario.add(new JLabel("Diagnostico:"));
        formulario.add(campoDiagnostico);

        formulario.add(new JLabel(""));
        formulario.add(new JLabel(""));

        // BOTOES
        JButton btnCadastrar =
                new JButton("Cadastrar Consulta");

        JButton btnAtualizar =
                new JButton("Atualizar Consulta");

        JButton btnExcluir =
                new JButton("Excluir Consulta");

        JButton btnLimpar =
                new JButton("Limpar Campos");

        JPanel botoes = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel inferior = new JPanel(
                new BorderLayout(5, 10)
        );

        inferior.setBorder(
                BorderFactory.createTitledBorder(
                        "Dados da Consulta"
                )
        );

        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);

        principal.add(inferior, BorderLayout.SOUTH);

        // EVENTOS
        btnBuscar.addActionListener(e -> buscarConsulta());
        btnListar.addActionListener(e -> listarConsultas());

        btnRecarregar.addActionListener(e -> {
            carregarCombos();
            listarConsultas();
        });

        btnCadastrar.addActionListener(
                e -> cadastrarConsulta()
        );

        btnAtualizar.addActionListener(
                e -> atualizarConsulta()
        );

        btnExcluir.addActionListener(
                e -> excluirConsulta()
        );

        btnLimpar.addActionListener(e -> limparCampos());

        tabela.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && tabela.getSelectedRow() >= 0) {

                        preencherCampos();
                    }
                });
    }

    // CARREGAR ANIMAIS E VETERINARIOS
    private void carregarCombos() {

        try {

            List<AnimalDTO> animais =
                    animalController.listarAnimais();

            List<FuncionarioDTO> funcionarios =
                    funcionarioController.listarFuncionarios();

            campoAnimal.removeAllItems();
            campoVeterinario.removeAllItems();

            for (AnimalDTO animal : animais) {
                campoAnimal.addItem(animal);
            }

            for (FuncionarioDTO funcionario : funcionarios) {

                if (ConsultaBO.ehVeterinario(funcionario)) {
                    campoVeterinario.addItem(funcionario);
                }
            }

            campoAnimal.setSelectedIndex(-1);
            campoVeterinario.setSelectedIndex(-1);

        } catch (SQLException e) {
            mostrarErro(
                    "Erro ao carregar cadastros: " +
                            e.getMessage()
            );
        }
    }

    // SELECIONAR ANIMAL
    private void selecionarAnimal(int codigo) {

        campoAnimal.setSelectedIndex(-1);

        for (int i = 0; i < campoAnimal.getItemCount(); i++) {

            AnimalDTO animal = campoAnimal.getItemAt(i);

            if (animal.getCodigo() == codigo) {
                campoAnimal.setSelectedIndex(i);
                return;
            }
        }
    }

    // SELECIONAR VETERINARIO
    private void selecionarVeterinario(int codigo) {

        campoVeterinario.setSelectedIndex(-1);

        for (int i = 0;
             i < campoVeterinario.getItemCount(); i++) {

            FuncionarioDTO f =
                    campoVeterinario.getItemAt(i);

            if (f.getCodigo() == codigo) {
                campoVeterinario.setSelectedIndex(i);
                return;
            }
        }
    }

    // ADICIONAR LINHA
    private void adicionarLinha(ConsultaDTO consulta) {

        modelo.addRow(new Object[]{
                consulta.getCodigo(),
                consulta.getDataConsulta(),
                consulta.getHorario(),
                consulta.getCodigoAnimal(),
                consulta.getCodigoVeterinario(),
                consulta.getDiagnostico(),
                consulta.getValor()
        });
    }

    // LISTAR CONSULTAS
    private void listarConsultas() {

        try {

            List<ConsultaDTO> consultas =
                    controller.listarConsultas();

            tabela.clearSelection();
            modelo.setRowCount(0);

            for (ConsultaDTO consulta : consultas) {
                adicionarLinha(consulta);
            }

            limparCampos();

        } catch (SQLException e) {
            mostrarErro(e.getMessage());
        }
    }

    // BUSCAR CONSULTA
    private void buscarConsulta() {

        try {

            int codigo = Integer.parseInt(
                    campoBusca.getText().trim()
            );

            ConsultaDTO consulta =
                    controller.buscarPorCodigo(codigo);

            tabela.clearSelection();
            modelo.setRowCount(0);
            limparCampos();

            if (consulta != null) {

                adicionarLinha(consulta);
                tabela.setRowSelectionInterval(0, 0);

            } else {
                JOptionPane.showMessageDialog(
                        this, "Consulta nao encontrada."
                );
            }

        } catch (NumberFormatException e) {
            mostrarErro("Informe um codigo inteiro valido.");

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // LER FORMULARIO
    private ConsultaDTO lerFormulario(int codigo) {

        AnimalDTO animal =
                (AnimalDTO) campoAnimal.getSelectedItem();

        FuncionarioDTO veterinario =
                (FuncionarioDTO) campoVeterinario
                        .getSelectedItem();

        if (animal == null) {
            throw new IllegalArgumentException(
                    "Selecione um animal.");
        }

        if (veterinario == null) {
            throw new IllegalArgumentException(
                    "Selecione um veterinario.");
        }

        LocalDate data = LocalDate.parse(
                campoData.getText().trim()
        );

        LocalTime horario = LocalTime.parse(
                campoHorario.getText().trim()
        );

        BigDecimal valor = new BigDecimal(
                campoValor.getText().trim().replace(",", ".")
        );

        String diagnostico = campoDiagnostico.getText().trim();

        if (diagnostico.isEmpty()) {
            diagnostico = null;
        }

        return new ConsultaDTO(
                codigo,
                data,
                horario,
                animal.getCodigo(),
                veterinario.getCodigo(),
                diagnostico,
                valor
        );
    }

    // CADASTRAR CONSULTA
    private void cadastrarConsulta() {

        if (tabela.getSelectedRow() >= 0) {
            mostrarErro(
                    "Clique em Limpar Campos antes de cadastrar."
            );
            return;
        }

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim()
            );

            controller.cadastrarConsulta(
                    lerFormulario(codigo)
            );

            JOptionPane.showMessageDialog(
                    this, "Consulta cadastrada com sucesso!"
            );

            listarConsultas();

        } catch (NumberFormatException e) {
            mostrarErro("Codigo ou valor invalido.");

        } catch (DateTimeParseException e) {
            mostrarErro(
                    "Use data AAAA-MM-DD e horario HH:MM."
            );

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // ATUALIZAR CONSULTA
    private void atualizarConsulta() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            mostrarErro("Selecione uma consulta.");
            return;
        }

        try {

            int codigo = Integer.parseInt(
                    tabela.getValueAt(linha, 0).toString()
            );

            boolean atualizado =
                    controller.atualizarConsulta(
                            lerFormulario(codigo)
                    );

            if (atualizado) {

                JOptionPane.showMessageDialog(
                        this, "Consulta atualizada!"
                );

                listarConsultas();

            } else {
                mostrarErro("Consulta nao encontrada.");
            }

        } catch (NumberFormatException e) {
            mostrarErro("Codigo ou valor invalido.");

        } catch (DateTimeParseException e) {
            mostrarErro(
                    "Use data AAAA-MM-DD e horario HH:MM."
            );

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // EXCLUIR CONSULTA
    private void excluirConsulta() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            mostrarErro("Selecione uma consulta.");
            return;
        }

        int codigo = Integer.parseInt(
                tabela.getValueAt(linha, 0).toString()
        );

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja excluir a consulta " + codigo + "?",
                "Confirmar Exclusao",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            boolean excluido =
                    controller.excluirConsulta(codigo);

            if (excluido) {

                JOptionPane.showMessageDialog(
                        this, "Consulta excluida!"
                );

                listarConsultas();

            } else {
                mostrarErro("Consulta nao encontrada.");
            }

        } catch (SQLException e) {

            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {

                mostrarErro(
                        "Nao foi possivel excluir. "
                                + "Existem registros vinculados a consulta."
                );

            } else {
                mostrarErro(e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // PREENCHER CAMPOS
    private void preencherCampos() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            return;
        }

        campoCodigo.setText(valorCelula(linha, 0));
        campoData.setText(valorCelula(linha, 1));
        campoHorario.setText(valorCelula(linha, 2));

        selecionarAnimal(
                Integer.parseInt(valorCelula(linha, 3))
        );

        selecionarVeterinario(
                Integer.parseInt(valorCelula(linha, 4))
        );

        campoDiagnostico.setText(valorCelula(linha, 5));
        campoValor.setText(valorCelula(linha, 6));

        campoCodigo.setEditable(false);
    }

    private String valorCelula(int linha, int coluna) {

        Object valor = tabela.getValueAt(linha, coluna);

        return valor == null ? "" : valor.toString();
    }

    // LIMPAR CAMPOS
    private void limparCampos() {

        tabela.clearSelection();

        campoCodigo.setText("");
        campoData.setText("");
        campoHorario.setText("");
        campoDiagnostico.setText("");
        campoValor.setText("");

        campoAnimal.setSelectedIndex(-1);
        campoVeterinario.setSelectedIndex(-1);

        campoCodigo.setEditable(true);
    }

    // MOSTRAR ERRO
    private void mostrarErro(String mensagem) {

        JOptionPane.showMessageDialog(
                this,
                mensagem,
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }
}