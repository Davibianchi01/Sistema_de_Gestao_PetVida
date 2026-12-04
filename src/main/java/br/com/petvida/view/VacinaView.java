package br.com.petvida.view;

import br.com.petvida.controller.AnimalController;
import br.com.petvida.controller.VacinaController;
import br.com.petvida.dto.AnimalDTO;
import br.com.petvida.dto.AplicacaoVacinaDTO;
import br.com.petvida.dto.VacinaDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VacinaView extends JFrame {

    private final VacinaController controller = new VacinaController();
    private final AnimalController animalController = new AnimalController();

    // Aba catalogo: o codigo da vacina precisa ser informado (nao e auto_increment).
    private final JTextField buscaVacina = new JTextField(10);
    private final JTextField codigoVacina = new JTextField();
    private final JTextField nomeVacina = new JTextField();
    private final JTextField fabricanteVacina = new JTextField();
    private final JTextField valorVacina = new JTextField();

    private final DefaultTableModel modeloVacinas = new DefaultTableModel(
            new Object[]{"Codigo", "Nome", "Fabricante", "Valor (R$)"}, 0) {
        @Override public boolean isCellEditable(int linha, int coluna) { return false; }
    };
    private final JTable tabelaVacinas = new JTable(modeloVacinas);
    private boolean carregandoVacinas = false;

    // Aba aplicacoes: chave composta (animal + vacina + data).
    private final JTextField buscaAnimal = new JTextField(10);
    private final JComboBox<AnimalDTO> comboAnimal = new JComboBox<>();
    private final JComboBox<VacinaDTO> comboVacina = new JComboBox<>();
    private final JTextField dataAplicacao = new JTextField();
    private final JLabel labelContagem = new JLabel("Aplicacoes listadas: 0");

    private final Map<Integer, String> nomesAnimais = new HashMap<>();
    private final Map<Integer, String> nomesVacinas = new HashMap<>();

    private final DefaultTableModel modeloAplicacoes = new DefaultTableModel(
            new Object[]{"Cod. Animal", "Animal", "Cod. Vacina", "Vacina", "Data Aplicacao"}, 0) {
        @Override public boolean isCellEditable(int linha, int coluna) { return false; }
    };
    private final JTable tabelaAplicacoes = new JTable(modeloAplicacoes);
    private boolean carregandoAplicacoes = false;

    public VacinaView() {
        setTitle("PetVida - Vacinas e Aplicacoes");
        setSize(1120, 660);
        setMinimumSize(new Dimension(940, 540));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Catalogo de Vacinas", criarAbaCatalogo());
        abas.addTab("Aplicacoes nos Animais", criarAbaAplicacoes());
        setContentPane(abas);

        carregarOpcoes();
        listarVacinas();
        listarAplicacoes();
    }

    private JPanel painelBase(String titulo) {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));
        return painel;
    }

    private JLabel titulo(String texto) {
        JLabel rotulo = new JLabel(texto, SwingConstants.CENTER);
        rotulo.setFont(new Font("Arial", Font.BOLD, 23));
        return rotulo;
    }

    private JPanel criarAbaCatalogo() {
        JPanel painel = painelBase("Catalogo");

        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar Todas");
        busca.add(new JLabel("Codigo:"));
        busca.add(buscaVacina);
        busca.add(btnBuscar);
        busca.add(btnListar);

        JPanel topo = new JPanel(new BorderLayout(5, 8));
        topo.add(titulo("CATALOGO DE VACINAS"), BorderLayout.NORTH);
        topo.add(busca, BorderLayout.SOUTH);
        painel.add(topo, BorderLayout.NORTH);

        configurarTabela(tabelaVacinas);
        painel.add(new JScrollPane(tabelaVacinas), BorderLayout.CENTER);

        JPanel campos = new JPanel(new GridLayout(2, 4, 10, 7));
        campos.add(new JLabel("Codigo:"));
        campos.add(new JLabel("Nome:"));
        campos.add(new JLabel("Fabricante (opcional):"));
        campos.add(new JLabel("Valor (R$):"));
        campos.add(codigoVacina);
        campos.add(nomeVacina);
        campos.add(fabricanteVacina);
        campos.add(valorVacina);

        JButton btnCadastrar = new JButton("Cadastrar Vacina");
        JButton btnAtualizar = new JButton("Atualizar Vacina");
        JButton btnExcluir = new JButton("Excluir Vacina");
        JButton btnLimpar = new JButton("Limpar");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel inferior = new JPanel(new BorderLayout(5, 6));
        inferior.setBorder(BorderFactory.createTitledBorder("Dados da Vacina"));
        inferior.add(campos, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);
        painel.add(inferior, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarVacina());
        btnListar.addActionListener(e -> listarVacinas());
        btnCadastrar.addActionListener(e -> cadastrarVacina());
        btnAtualizar.addActionListener(e -> atualizarVacina());
        btnExcluir.addActionListener(e -> excluirVacina());
        btnLimpar.addActionListener(e -> limparVacina());

        tabelaVacinas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !carregandoVacinas &&
                    tabelaVacinas.getSelectedRow() >= 0) preencherVacina();
        });
        return painel;
    }

    private JPanel criarAbaAplicacoes() {
        JPanel painel = painelBase("Aplicacoes");
        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton btnFiltrar = new JButton("Filtrar Animal");
        JButton btnListar = new JButton("Listar Todas");
        JButton btnRecarregar = new JButton("Atualizar Cadastros");
        busca.add(new JLabel("Codigo do animal:"));
        busca.add(buscaAnimal);
        busca.add(btnFiltrar);
        busca.add(btnListar);
        busca.add(btnRecarregar);

        JPanel topo = new JPanel(new BorderLayout(5, 8));
        topo.add(titulo("VACINAS APLICADAS NOS ANIMAIS"), BorderLayout.NORTH);
        topo.add(busca, BorderLayout.SOUTH);
        painel.add(topo, BorderLayout.NORTH);

        configurarTabela(tabelaAplicacoes);
        painel.add(new JScrollPane(tabelaAplicacoes), BorderLayout.CENTER);

        // Selecoes exibem nome e codigo, mas gravam somente as chaves.
        comboAnimal.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof AnimalDTO a)
                    setText(a.getCodigo() + " - " + a.getNome());
                else setText("Selecione um animal");
                return this;
            }
        });
        comboVacina.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof VacinaDTO v)
                    setText(v.getCodigo() + " - " + v.getNome());
                else setText("Selecione uma vacina");
                return this;
            }
        });

        JPanel campos = new JPanel(new GridLayout(2, 3, 10, 7));
        campos.add(new JLabel("Animal:"));
        campos.add(new JLabel("Vacina:"));
        campos.add(new JLabel("Data da aplicacao (AAAA-MM-DD):"));
        campos.add(comboAnimal);
        campos.add(comboVacina);
        campos.add(dataAplicacao);

        JButton btnCadastrar = new JButton("Registrar Aplicacao");
        JButton btnAtualizar = new JButton("Atualizar Aplicacao");
        JButton btnExcluir = new JButton("Excluir Aplicacao");
        JButton btnLimpar = new JButton("Limpar");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel inferior = new JPanel(new BorderLayout(5, 6));
        inferior.setBorder(BorderFactory.createTitledBorder("Registro de Vacinacao"));
        inferior.add(campos, BorderLayout.CENTER);
        inferior.add(botoes, BorderLayout.SOUTH);
        labelContagem.setBorder(new EmptyBorder(4, 6, 0, 0));
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.add(botoes, BorderLayout.NORTH);
        rodape.add(labelContagem, BorderLayout.SOUTH);
        inferior.add(rodape, BorderLayout.SOUTH);
        painel.add(inferior, BorderLayout.SOUTH);

        btnFiltrar.addActionListener(e -> filtrarAplicacoes());
        btnListar.addActionListener(e -> listarAplicacoes());
        btnRecarregar.addActionListener(e -> {
            carregarOpcoes();
            listarAplicacoes();
        });
        btnCadastrar.addActionListener(e -> cadastrarAplicacao());
        btnAtualizar.addActionListener(e -> atualizarAplicacao());
        btnExcluir.addActionListener(e -> excluirAplicacao());
        btnLimpar.addActionListener(e -> limparAplicacao());

        tabelaAplicacoes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !carregandoAplicacoes &&
                    tabelaAplicacoes.getSelectedRow() >= 0) preencherAplicacao();
        });
        return painel;
    }

    private void configurarTabela(JTable tabela) {
        tabela.setRowHeight(27);
        tabela.setAutoCreateRowSorter(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    // ================================== CATALOGO ==================================

    private void substituirTabelaVacinas(List<VacinaDTO> vacinas) {
        carregandoVacinas = true;
        try {
            tabelaVacinas.clearSelection();
            modeloVacinas.setRowCount(0);
            for (VacinaDTO v : vacinas) {
                modeloVacinas.addRow(new Object[]{
                        v.getCodigo(), v.getNome(), v.getFabricante(), v.getValor()
                });
            }
        } finally {
            carregandoVacinas = false;
        }
    }

    private void listarVacinas() {
        try {
            substituirTabelaVacinas(controller.listarVacinas());
            limparVacina();
        } catch (SQLException e) { erroSql(e, "listar vacinas"); }
    }

    private void buscarVacina() {
        try {
            int codigo = Integer.parseInt(buscaVacina.getText().trim());
            VacinaDTO vacina = controller.buscarPorCodigo(codigo);
            substituirTabelaVacinas(vacina == null ? List.of() : List.of(vacina));
            limparVacina();
            if (vacina == null) mensagem("Vacina nao encontrada.");
            else tabelaVacinas.setRowSelectionInterval(0, 0);
        } catch (NumberFormatException e) { erro("Informe um codigo inteiro valido."); }
          catch (SQLException | IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private VacinaDTO lerVacina(int codigo) {
        String fabricante = fabricanteVacina.getText().trim();
        BigDecimal preco = new BigDecimal(valorVacina.getText().trim().replace(",", "."));
        return new VacinaDTO(codigo, nomeVacina.getText().trim(),
                fabricante.isEmpty() ? null : fabricante, preco);
    }

    private void cadastrarVacina() {
        if (tabelaVacinas.getSelectedRow() >= 0) {
            erro("Clique em Limpar antes de cadastrar uma nova vacina.");
            return;
        }
        try {
            int codigo = Integer.parseInt(codigoVacina.getText().trim());
            controller.cadastrarVacina(lerVacina(codigo));
            mensagem("Vacina cadastrada com sucesso!");
            listarVacinas();
            carregarOpcoes();
        } catch (NumberFormatException e) { erro("Codigo ou valor numerico invalido."); }
          catch (SQLException e) { erroSql(e, "cadastrar vacina"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void atualizarVacina() {
        int linha = linhaSelecionada(tabelaVacinas);
        if (linha < 0) { erro("Selecione uma vacina na tabela."); return; }
        try {
            int codigo = (Integer) modeloVacinas.getValueAt(linha, 0);
            boolean alterou = controller.atualizarVacina(lerVacina(codigo));
            if (alterou) {
                mensagem("Vacina atualizada com sucesso!");
                listarVacinas();
                carregarOpcoes();
            } else erro("Vacina nao encontrada.");
        } catch (NumberFormatException e) { erro("Valor numerico invalido."); }
          catch (SQLException e) { erroSql(e, "atualizar vacina"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void excluirVacina() {
        int linha = linhaSelecionada(tabelaVacinas);
        if (linha < 0) { erro("Selecione uma vacina na tabela."); return; }
        int codigo = (Integer) modeloVacinas.getValueAt(linha, 0);
        String nome = String.valueOf(modeloVacinas.getValueAt(linha, 1));
        if (!confirmar("Excluir a vacina " + nome + " (codigo " + codigo + ")?")) return;
        try {
            if (controller.excluirVacina(codigo)) {
                mensagem("Vacina excluida.");
                listarVacinas();
                carregarOpcoes();
            } else erro("Vacina nao encontrada.");
        } catch (SQLException e) { erroSql(e, "excluir vacina"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void preencherVacina() {
        int linha = linhaSelecionada(tabelaVacinas);
        if (linha < 0) return;
        codigoVacina.setText(celula(modeloVacinas, linha, 0));
        nomeVacina.setText(celula(modeloVacinas, linha, 1));
        fabricanteVacina.setText(celula(modeloVacinas, linha, 2));
        valorVacina.setText(celula(modeloVacinas, linha, 3));
        codigoVacina.setEditable(false);
    }

    private void limparVacina() {
        tabelaVacinas.clearSelection();
        codigoVacina.setText("");
        nomeVacina.setText("");
        fabricanteVacina.setText("");
        valorVacina.setText("");
        codigoVacina.setEditable(true);
    }

    // ================================= APLICACOES =================================

    private void carregarOpcoes() {
        try {
            List<AnimalDTO> animais = animalController.listarAnimais();
            List<VacinaDTO> vacinas = controller.listarVacinas();
            nomesAnimais.clear();
            nomesVacinas.clear();
            comboAnimal.removeAllItems();
            comboVacina.removeAllItems();
            for (AnimalDTO a : animais) {
                nomesAnimais.put(a.getCodigo(), a.getNome());
                comboAnimal.addItem(a);
            }
            for (VacinaDTO v : vacinas) {
                nomesVacinas.put(v.getCodigo(), v.getNome());
                comboVacina.addItem(v);
            }
            comboAnimal.setSelectedIndex(-1);
            comboVacina.setSelectedIndex(-1);
        } catch (SQLException e) { erroSql(e, "carregar animais e vacinas"); }
    }

    private void substituirTabelaAplicacoes(List<AplicacaoVacinaDTO> aplicacoes) {
        carregandoAplicacoes = true;
        try {
            tabelaAplicacoes.clearSelection();
            modeloAplicacoes.setRowCount(0);
            for (AplicacaoVacinaDTO a : aplicacoes) {
                modeloAplicacoes.addRow(new Object[]{
                        a.getCodigoAnimal(), nomesAnimais.getOrDefault(a.getCodigoAnimal(), "—"),
                        a.getCodigoVacina(), nomesVacinas.getOrDefault(a.getCodigoVacina(), "—"),
                        a.getDataAplicacao()
                });
            }
            labelContagem.setText("Aplicacoes listadas: " + aplicacoes.size());
        } finally {
            carregandoAplicacoes = false;
        }
    }

    private void listarAplicacoes() {
        try {
            substituirTabelaAplicacoes(controller.listarAplicacoes());
            limparAplicacao();
        } catch (SQLException e) { erroSql(e, "listar aplicacoes"); }
    }

    private void filtrarAplicacoes() {
        try {
            int codigoAnimal = Integer.parseInt(buscaAnimal.getText().trim());
            substituirTabelaAplicacoes(controller.listarAplicacoesPorAnimal(codigoAnimal));
            limparAplicacao();
        } catch (NumberFormatException e) { erro("Informe o codigo numerico do animal."); }
          catch (SQLException | IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private AplicacaoVacinaDTO lerAplicacao() {
        AnimalDTO animal = (AnimalDTO) comboAnimal.getSelectedItem();
        VacinaDTO vacina = (VacinaDTO) comboVacina.getSelectedItem();
        if (animal == null || vacina == null)
            throw new IllegalArgumentException("Selecione um animal e uma vacina.");
        LocalDate data = LocalDate.parse(dataAplicacao.getText().trim());
        return new AplicacaoVacinaDTO(animal.getCodigo(), vacina.getCodigo(), data);
    }

    private AplicacaoVacinaDTO aplicacaoSelecionada() {
        int linha = linhaSelecionada(tabelaAplicacoes);
        if (linha < 0) throw new IllegalArgumentException("Selecione uma aplicacao na tabela.");
        return new AplicacaoVacinaDTO(
                (Integer) modeloAplicacoes.getValueAt(linha, 0),
                (Integer) modeloAplicacoes.getValueAt(linha, 2),
                (LocalDate) modeloAplicacoes.getValueAt(linha, 4)
        );
    }

    private void cadastrarAplicacao() {
        if (tabelaAplicacoes.getSelectedRow() >= 0) {
            erro("Clique em Limpar antes de registrar uma nova aplicacao."); return;
        }
        try {
            controller.cadastrarAplicacao(lerAplicacao());
            mensagem("Aplicacao registrada com sucesso!");
            listarAplicacoes();
        } catch (DateTimeParseException e) { erro("Data invalida. Use AAAA-MM-DD."); }
          catch (SQLException e) { erroSql(e, "registrar aplicacao"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void atualizarAplicacao() {
        try {
            AplicacaoVacinaDTO original = aplicacaoSelecionada();
            AplicacaoVacinaDTO nova = lerAplicacao();
            if (controller.atualizarAplicacao(original, nova)) {
                mensagem("Aplicacao atualizada com sucesso!");
                listarAplicacoes();
            } else erro("Registro nao encontrado no banco.");
        } catch (DateTimeParseException e) { erro("Data invalida. Use AAAA-MM-DD."); }
          catch (SQLException e) { erroSql(e, "atualizar aplicacao"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void excluirAplicacao() {
        try {
            AplicacaoVacinaDTO registro = aplicacaoSelecionada();
            if (!confirmar("Excluir o registro de vacinacao do animal " +
                    registro.getCodigoAnimal() + " na data " + registro.getDataAplicacao() + "?")) return;
            if (controller.excluirAplicacao(registro)) {
                mensagem("Registro excluido.");
                listarAplicacoes();
            } else erro("Registro nao encontrado.");
        } catch (SQLException e) { erroSql(e, "excluir aplicacao"); }
          catch (IllegalArgumentException e) { erro(e.getMessage()); }
    }

    private void preencherAplicacao() {
        int linha = linhaSelecionada(tabelaAplicacoes);
        if (linha < 0) return;
        selecionarAnimal((Integer) modeloAplicacoes.getValueAt(linha, 0));
        selecionarVacina((Integer) modeloAplicacoes.getValueAt(linha, 2));
        dataAplicacao.setText(celula(modeloAplicacoes, linha, 4));
    }

    private void selecionarAnimal(int codigo) {
        comboAnimal.setSelectedIndex(-1);
        for (int i = 0; i < comboAnimal.getItemCount(); i++) {
            if (comboAnimal.getItemAt(i).getCodigo() == codigo) {
                comboAnimal.setSelectedIndex(i); return;
            }
        }
    }

    private void selecionarVacina(int codigo) {
        comboVacina.setSelectedIndex(-1);
        for (int i = 0; i < comboVacina.getItemCount(); i++) {
            if (comboVacina.getItemAt(i).getCodigo() == codigo) {
                comboVacina.setSelectedIndex(i); return;
            }
        }
    }

    private void limparAplicacao() {
        tabelaAplicacoes.clearSelection();
        comboAnimal.setSelectedIndex(-1);
        comboVacina.setSelectedIndex(-1);
        dataAplicacao.setText("");
    }

    // ================================= AUXILIARES =================================

    private int linhaSelecionada(JTable tabela) {
        int visual = tabela.getSelectedRow();
        return visual < 0 ? -1 : tabela.convertRowIndexToModel(visual);
    }

    private String celula(DefaultTableModel modelo, int linha, int coluna) {
        Object valor = modelo.getValueAt(linha, coluna);
        return valor == null ? "" : valor.toString();
    }

    private boolean confirmar(String pergunta) {
        return JOptionPane.showConfirmDialog(this, pergunta, "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void mensagem(String texto) {
        JOptionPane.showMessageDialog(this, texto);
    }

    private void erro(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private void erroSql(SQLException e, String acao) {
        String estado = e.getSQLState();
        if (estado != null && estado.startsWith("23")) {
            erro("Nao foi possivel " + acao + ". Pode existir um registro duplicado " +
                    "ou um vinculo que impede a operacao. Detalhes: " + e.getMessage());
        } else {
            erro("Erro ao " + acao + ": " + e.getMessage());
        }
    }
}