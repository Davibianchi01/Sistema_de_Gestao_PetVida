package br.com.petvida.view;

import br.com.petvida.controller.AnimalController;
import br.com.petvida.controller.EspecieController;
import br.com.petvida.controller.RacaController;
import br.com.petvida.controller.TutorController;
import br.com.petvida.dto.AnimalDTO;
import br.com.petvida.dto.EspecieDTO;
import br.com.petvida.dto.RacaDTO;
import br.com.petvida.dto.TutorDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AnimalView extends JFrame {

    // CONTROLADORES - PADRAO MVC
    private final AnimalController animalController = new AnimalController();
    private final TutorController tutorController = new TutorController();
    private final EspecieController especieController = new EspecieController();
    private final RacaController racaController = new RacaController();

    // CAMPOS DO FORMULARIO
    private final JTextField campoBusca = new JTextField(12);
    private final JTextField campoCodigo = new JTextField();
    private final JTextField campoNome = new JTextField();
    private final JComboBox<EspecieDTO> campoEspecie = new JComboBox<>();
    private final JComboBox<RacaDTO> campoRaca = new JComboBox<>();
    private final JComboBox<String> campoSexo =
            new JComboBox<>(new String[]{"M", "F"});
    private final JTextField campoNascimento = new JTextField();
    private final JTextField campoPeso = new JTextField();
    private final JComboBox<TutorDTO> campoTutor = new JComboBox<>();

    // TABELA
    private final DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[]{
                    "Código", "Nome", "Espécie", "Raça",
                    "Sexo", "Nascimento", "Peso", "CPF Tutor"
            }, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private final JTable tabela = new JTable(modeloTabela);

    // Mantem os DTOs na mesma ordem das linhas do modelo da tabela.
    // Assim, a ordenacao visual nao faz perder os codigos de especie e raca.
    private List<AnimalDTO> animaisExibidos = List.of();
    private boolean atualizandoTabela = false;
    private boolean alterandoEspecieProgramaticamente = false;

    public AnimalView() {
        setTitle("PetVida - Gerenciamento de Animais");
        setSize(1180, 700);
        setMinimumSize(new Dimension(950, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
        carregarTutores();
        carregarEspecies();
        listarAnimais();
    }

    // INICIAR COMPONENTES DA INTERFACE
    private void iniciarComponentes() {
        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(principal);

        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE ANIMAIS", SwingConstants.CENTER
        );
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnTutores = new JButton("Atualizar Tutores");
        JButton btnClassificacoes = new JButton("Atualizar Espécies/Raças");

        painelBusca.add(new JLabel("Código:"));
        painelBusca.add(campoBusca);
        painelBusca.add(btnBuscar);
        painelBusca.add(btnListar);
        painelBusca.add(btnTutores);
        painelBusca.add(btnClassificacoes);

        JPanel superior = new JPanel(new BorderLayout(5, 10));
        superior.add(titulo, BorderLayout.NORTH);
        superior.add(painelBusca, BorderLayout.SOUTH);
        principal.add(superior, BorderLayout.NORTH);

        tabela.setRowHeight(28);
        tabela.setAutoCreateRowSorter(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] larguras = {80, 150, 110, 150, 60, 120, 90, 150};
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i)
                    .setPreferredWidth(larguras[i]);
        }
        principal.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Nomes amigaveis nos tres JComboBox.
        campoTutor.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, foco);
                if (valor instanceof TutorDTO tutor) {
                    setText(tutor.getNome() + " - " + tutor.getCpf());
                } else {
                    setText("Selecione um tutor");
                }
                return this;
            }
        });

        campoEspecie.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, foco);
                setText(valor instanceof EspecieDTO especie
                        ? especie.getNome() : "Selecione uma espécie");
                return this;
            }
        });

        campoRaca.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, foco);
                setText(valor instanceof RacaDTO raca
                        ? raca.getNome() : "Selecione uma raça");
                return this;
            }
        });
        campoRaca.setEnabled(false);

        // FORMULARIO: QUATRO LINHAS, DOIS CAMPOS POR LINHA
        JPanel formulario = new JPanel(new GridLayout(4, 4, 10, 10));
        formulario.add(new JLabel("Código:"));
        formulario.add(campoCodigo);
        formulario.add(new JLabel("Nome:"));
        formulario.add(campoNome);

        formulario.add(new JLabel("Espécie:"));
        formulario.add(campoEspecie);
        formulario.add(new JLabel("Raça:"));
        formulario.add(campoRaca);

        formulario.add(new JLabel("Sexo:"));
        formulario.add(campoSexo);
        formulario.add(new JLabel("Nascimento (AAAA-MM-DD):"));
        formulario.add(campoNascimento);

        formulario.add(new JLabel("Peso (kg):"));
        formulario.add(campoPeso);
        formulario.add(new JLabel("Tutor:"));
        formulario.add(campoTutor);

        JButton btnCadastrar = new JButton("Cadastrar Animal");
        JButton btnAtualizar = new JButton("Atualizar Animal");
        JButton btnExcluir = new JButton("Excluir Animal");
        JButton btnLimpar = new JButton("Limpar Campos");

        JPanel botoes = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );
        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel inferior = new JPanel(new BorderLayout(5, 10));
        inferior.setBorder(
                BorderFactory.createTitledBorder("Dados do Animal")
        );
        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);
        principal.add(inferior, BorderLayout.SOUTH);

        // EVENTOS
        btnBuscar.addActionListener(e -> buscarAnimal());
        btnListar.addActionListener(e -> listarAnimais());
        btnTutores.addActionListener(e -> carregarTutores());
        btnClassificacoes.addActionListener(e -> carregarEspecies());
        btnCadastrar.addActionListener(e -> cadastrarAnimal());
        btnAtualizar.addActionListener(e -> atualizarAnimal());
        btnExcluir.addActionListener(e -> excluirAnimal());
        btnLimpar.addActionListener(e -> limparCampos());

        // Ao mudar a especie, traz somente as racas relacionadas a ela.
        campoEspecie.addActionListener(e -> {
            if (!alterandoEspecieProgramaticamente) {
                carregarRacasPorEspecie(null, null);
            }
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !atualizandoTabela
                    && tabela.getSelectedRow() >= 0) {
                preencherCampos();
            }
        });
    }

    // CARREGAR TUTORES CADASTRADOS
    private void carregarTutores() {
        TutorDTO anterior = (TutorDTO) campoTutor.getSelectedItem();
        String cpfAnterior = anterior == null ? null : anterior.getCpf();

        try {
            List<TutorDTO> tutores = tutorController.listarTutores();
            campoTutor.removeAllItems();
            for (TutorDTO tutor : tutores) {
                campoTutor.addItem(tutor);
            }
            selecionarTutorPorCpf(cpfAnterior);
        } catch (SQLException e) {
            mostrarErro("Erro ao carregar tutores: " + e.getMessage());
        }
    }

    private void selecionarTutorPorCpf(String cpf) {
        campoTutor.setSelectedIndex(-1);
        if (cpf == null) {
            return;
        }
        for (int i = 0; i < campoTutor.getItemCount(); i++) {
            TutorDTO tutor = campoTutor.getItemAt(i);
            if (cpf.equals(tutor.getCpf())) {
                campoTutor.setSelectedIndex(i);
                return;
            }
        }
    }

    // BUSCAR ESPECIES DO MYSQL E PRESERVAR A SELECAO EXISTENTE
    private void carregarEspecies() {
        EspecieDTO selecionada =
                (EspecieDTO) campoEspecie.getSelectedItem();
        RacaDTO racaSelecionada = (RacaDTO) campoRaca.getSelectedItem();

        Integer codigoEspecieAnterior = selecionada == null
                ? null : selecionada.getCodigo();
        Integer codigoRacaAnterior = racaSelecionada == null
                ? null : racaSelecionada.getCodigo();

        boolean carregou = false;
        alterandoEspecieProgramaticamente = true;
        try {
            List<EspecieDTO> especies = especieController.listarEspecies();
            campoEspecie.removeAllItems();
            for (EspecieDTO especie : especies) {
                campoEspecie.addItem(especie);
            }
            selecionarEspecie(codigoEspecieAnterior, null);
            carregou = true;
        } catch (SQLException e) {
            campoEspecie.removeAllItems();
            mostrarErro("Erro ao carregar espécies: " + e.getMessage());
        } finally {
            alterandoEspecieProgramaticamente = false;
        }

        if (carregou) {
            carregarRacasPorEspecie(codigoRacaAnterior, null);
        } else {
            campoRaca.removeAllItems();
            campoRaca.setEnabled(false);
        }
    }

    // BUSCAR APENAS RACAS DA ESPECIE ATUAL
    private void carregarRacasPorEspecie(Integer codigoRaca, String nomeRaca) {
        campoRaca.removeAllItems();
        campoRaca.setEnabled(false);

        EspecieDTO especie = (EspecieDTO) campoEspecie.getSelectedItem();
        if (especie == null) {
            return;
        }

        try {
            List<RacaDTO> racas =
                    racaController.listarRacasPorEspecie(especie.getCodigo());

            for (RacaDTO raca : racas) {
                // Defesa adicional: nunca exibir raca de outra especie.
                if (raca.getCodigoEspecie() == especie.getCodigo()) {
                    campoRaca.addItem(raca);
                }
            }

            campoRaca.setEnabled(campoRaca.getItemCount() > 0);
            selecionarRaca(codigoRaca, nomeRaca);
        } catch (SQLException e) {
            campoRaca.removeAllItems();
            campoRaca.setEnabled(false);
            mostrarErro("Erro ao carregar raças: " + e.getMessage());
        }
    }

    // SELECIONAR ESPECIE PELO ID; SE NECESSARIO, PELO NOME ANTIGO
    private void selecionarEspecie(Integer codigo, String nome) {
        campoEspecie.setSelectedIndex(-1);
        for (int i = 0; i < campoEspecie.getItemCount(); i++) {
            EspecieDTO especie = campoEspecie.getItemAt(i);
            if (codigo != null && especie.getCodigo() == codigo ||
                    codigo == null && nome != null &&
                            especie.getNome().equalsIgnoreCase(nome.trim())) {
                campoEspecie.setSelectedIndex(i);
                return;
            }
        }
    }

    // SELECIONAR RACA PELO ID; SE NECESSARIO, PELO NOME ANTIGO
    private void selecionarRaca(Integer codigo, String nome) {
        campoRaca.setSelectedIndex(-1);
        for (int i = 0; i < campoRaca.getItemCount(); i++) {
            RacaDTO raca = campoRaca.getItemAt(i);
            if (codigo != null && raca.getCodigo() == codigo ||
                    codigo == null && nome != null &&
                            raca.getNome().equalsIgnoreCase(nome.trim())) {
                campoRaca.setSelectedIndex(i);
                return;
            }
        }
    }

    // TRANSFERIR UM DTO PARA A TABELA
    private void adicionarLinha(AnimalDTO animal) {
        modeloTabela.addRow(new Object[]{
                animal.getCodigo(),
                animal.getNome(),
                animal.getEspecie(),
                animal.getRaca(),
                animal.getSexo(),
                animal.getDataNascimento(),
                animal.getPeso(),
                animal.getCpfTutor()
        });
    }

    private void atualizarTabela(List<AnimalDTO> animais) {
        atualizandoTabela = true;
        try {
            tabela.clearSelection();
            modeloTabela.setRowCount(0);
            animaisExibidos = List.copyOf(animais);
            for (AnimalDTO animal : animaisExibidos) {
                adicionarLinha(animal);
            }
        } finally {
            atualizandoTabela = false;
        }
    }

    // LISTAR ANIMAIS
    private void listarAnimais() {
        try {
            atualizarTabela(animalController.listarAnimais());
            limparCampos();
        } catch (SQLException e) {
            mostrarErro("Erro ao listar animais: " + e.getMessage());
        }
    }

    // BUSCAR ANIMAL PELO CODIGO
    private void buscarAnimal() {
        try {
            int codigo = Integer.parseInt(campoBusca.getText().trim());
            if (codigo <= 0) {
                throw new IllegalArgumentException("Informe um código positivo.");
            }

            AnimalDTO animal = animalController.buscarPorCodigo(codigo);
            if (animal == null) {
                atualizarTabela(List.of());
                limparCampos();
                JOptionPane.showMessageDialog(this, "Animal não encontrado.");
                return;
            }

            atualizarTabela(List.of(animal));
            tabela.setRowSelectionInterval(0, 0);
        } catch (NumberFormatException e) {
            mostrarErro("Informe um código inteiro válido.");
        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // LER O FORMULARIO E GERAR DTO COM AMBOS OS CODIGOS
    private AnimalDTO lerFormulario(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Informe um código positivo.");
        }

        String nome = campoNome.getText().trim();
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do animal.");
        }

        EspecieDTO especie = (EspecieDTO) campoEspecie.getSelectedItem();
        RacaDTO raca = (RacaDTO) campoRaca.getSelectedItem();
        TutorDTO tutor = (TutorDTO) campoTutor.getSelectedItem();

        if (especie == null) {
            throw new IllegalArgumentException("Selecione uma espécie cadastrada.");
        }
        if (raca == null) {
            throw new IllegalArgumentException("Selecione uma raça cadastrada.");
        }
        if (raca.getCodigoEspecie() != especie.getCodigo()) {
            throw new IllegalArgumentException(
                    "A raça selecionada não pertence à espécie escolhida."
            );
        }
        if (tutor == null) {
            throw new IllegalArgumentException("Selecione um tutor cadastrado.");
        }

        LocalDate nascimento =
                LocalDate.parse(campoNascimento.getText().trim());
        BigDecimal peso = new BigDecimal(
                campoPeso.getText().trim().replace(",", ".")
        );

        // Os nomes antigos continuam preenchidos para manter
        // compatibilidade com o AnimalBO e o AnimalDAO durante a migracao.
        AnimalDTO animal = new AnimalDTO(
                codigo,
                nome,
                especie.getNome(),
                raca.getNome(),
                (String) campoSexo.getSelectedItem(),
                nascimento,
                peso,
                tutor.getCpf()
        );
        animal.setCodigoEspecie(especie.getCodigo());
        animal.setCodigoRaca(raca.getCodigo());
        return animal;
    }

    // CADASTRAR ANIMAL
    private void cadastrarAnimal() {
        if (tabela.getSelectedRow() >= 0) {
            mostrarErro("Clique em Limpar Campos antes de cadastrar.");
            return;
        }
        try {
            int codigo = Integer.parseInt(campoCodigo.getText().trim());
            AnimalDTO animal = lerFormulario(codigo);
            animalController.cadastrarAnimal(animal);
            JOptionPane.showMessageDialog(this,
                    "Animal cadastrado com sucesso!");
            listarAnimais();
        } catch (NumberFormatException e) {
            mostrarErro("Código ou peso inválido.");
        } catch (DateTimeParseException e) {
            mostrarErro("Data inválida. Use AAAA-MM-DD.");
        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // ATUALIZAR ANIMAL SELECIONADO
    private void atualizarAnimal() {
        int linhaVisual = tabela.getSelectedRow();
        if (linhaVisual < 0) {
            mostrarErro("Selecione um animal para atualizar.");
            return;
        }
        try {
            int linhaModelo = tabela.convertRowIndexToModel(linhaVisual);
            int codigo = animaisExibidos.get(linhaModelo).getCodigo();
            AnimalDTO animal = lerFormulario(codigo);
            boolean atualizado = animalController.atualizarAnimal(animal);

            if (atualizado) {
                JOptionPane.showMessageDialog(this,
                        "Animal atualizado com sucesso!");
                listarAnimais();
            } else {
                mostrarErro("Animal não encontrado.");
            }
        } catch (NumberFormatException e) {
            mostrarErro("Código ou peso inválido.");
        } catch (DateTimeParseException e) {
            mostrarErro("Data inválida. Use AAAA-MM-DD.");
        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // EXCLUIR ANIMAL SELECIONADO
    private void excluirAnimal() {
        int linhaVisual = tabela.getSelectedRow();
        if (linhaVisual < 0) {
            mostrarErro("Selecione um animal para excluir.");
            return;
        }

        int linhaModelo = tabela.convertRowIndexToModel(linhaVisual);
        AnimalDTO animal = animaisExibidos.get(linhaModelo);
        int codigo = animal.getCodigo();
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja excluir o animal " + animal.getNome()
                        + " (código " + codigo + ")?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean excluido = animalController.excluirAnimal(codigo);
            if (excluido) {
                JOptionPane.showMessageDialog(this,
                        "Animal excluído com sucesso!");
                listarAnimais();
            } else {
                mostrarErro("O animal não foi excluído. "
                        + "Ele pode possuir consultas ou vacinas relacionadas.");
            }
        } catch (SQLException e) {
            String estado = e.getSQLState();
            if (estado != null && estado.startsWith("23")) {
                mostrarErro("Não é possível excluir este animal. "
                        + "Existem registros relacionados no banco.");
            } else {
                mostrarErro(e.getMessage());
            }
        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        }
    }

    // PREENCHER O FORMULARIO COM OS CODIGOS REAIS DO DTO
    private void preencherCampos() {
        int linhaVisual = tabela.getSelectedRow();
        if (linhaVisual < 0) {
            return;
        }
        int linhaModelo = tabela.convertRowIndexToModel(linhaVisual);
        if (linhaModelo < 0 || linhaModelo >= animaisExibidos.size()) {
            return;
        }

        AnimalDTO animal = animaisExibidos.get(linhaModelo);
        campoCodigo.setText(String.valueOf(animal.getCodigo()));
        campoNome.setText(animal.getNome());
        campoSexo.setSelectedItem(animal.getSexo());
        campoNascimento.setText(animal.getDataNascimento() == null
                ? "" : animal.getDataNascimento().toString());
        campoPeso.setText(animal.getPeso() == null
                ? "" : animal.getPeso().toString());
        selecionarTutorPorCpf(animal.getCpfTutor());

        // Evita uma busca intermediaria de racas ao selecionar especie.
        alterandoEspecieProgramaticamente = true;
        try {
            selecionarEspecie(animal.getCodigoEspecie(), animal.getEspecie());
        } finally {
            alterandoEspecieProgramaticamente = false;
        }
        carregarRacasPorEspecie(animal.getCodigoRaca(), animal.getRaca());
        campoCodigo.setEditable(false);
    }

    // LIMPAR CAMPOS SEM SELECIONAR ESPECIE OU RACA POR ENGANO
    private void limparCampos() {
        tabela.clearSelection();
        campoCodigo.setText("");
        campoNome.setText("");
        campoEspecie.setSelectedIndex(-1);
        campoRaca.removeAllItems();
        campoRaca.setEnabled(false);
        campoSexo.setSelectedIndex(0);
        campoNascimento.setText("");
        campoPeso.setText("");
        campoTutor.setSelectedIndex(-1);
        campoCodigo.setEditable(true);
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(
                this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE
        );
    }
}