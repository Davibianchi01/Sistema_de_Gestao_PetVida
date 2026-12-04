package br.com.petvida.view;

import br.com.petvida.util.FormatadorMoedaTabelas;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

/**
 * Tela inicial moderna do PetVida.
 * Mantem os modulos ja desenvolvidos e nao altera BO, DAO, DTO ou MySQL.
 */
public class MainView extends JFrame {

    private static final Color AZUL_ESCURO = new Color(23, 42, 62);
    private static final Color AZUL_MENU = new Color(31, 55, 78);
    private static final Color VERDE = new Color(15, 145, 133);
    private static final Color FUNDO = new Color(244, 247, 251);
    private static final Color BRANCO = Color.WHITE;
    private static final Color TEXTO = new Color(32, 47, 64);
    private static final Color SECUNDARIO = new Color(103, 119, 135);
    private static final Color BORDA = new Color(221, 230, 237);

    // Todas as telas compartilham uma unica janela principal.
    private static final String TELA_INICIO = "inicio";

    // Altura inicial compacta das tabelas que possuem formularios abaixo.
    // A tabela continua rolavel e cresce quando ha altura disponivel.
    // Inclui os paines com abas (Procedimentos e Vacinas).
    private static final Map<String, Integer> ALTURA_TABELAS = Map.of(
            "Tutores", 215,
            "Consultas", 195,
            "Procedimentos", 180,
            "Vacinas", 180,
            "Pagamentos", 195,
            "Funcionários", 200
    );
    private final CardLayout gerenciadorTelas = new CardLayout();
    private final JPanel areaDeTrabalho = new JPanel(gerenciadorTelas);
    private final Map<String, JPanel> paineisAbertos = new LinkedHashMap<>();
    private final Map<String, JFrame> janelasDeApoio = new LinkedHashMap<>();
    private final Map<String, JButton> botoesDeNavegacao = new LinkedHashMap<>();
    private JButton botaoInicio;
    private JScrollPane paginaInicial;

    private final List<Modulo> modulos = List.of(
            new Modulo("Tutores", "TU", "Cadastros e responsáveis", new Color(33, 143, 137), TutorView::new),
            new Modulo("Animais", "AN", "Pacientes da clínica", new Color(55, 127, 197), AnimalView::new),
            new Modulo("Consultas", "CO", "Atendimentos veterinários", new Color(124, 94, 194), ConsultaView::new),
            new Modulo("Procedimentos", "PR", "Serviços e procedimentos", new Color(205, 131, 55), ProcedimentoView::new),
            new Modulo("Vacinas", "VA", "Vacinação e histórico", new Color(40, 150, 110), VacinaView::new),
            new Modulo("Pagamentos", "PA", "Registro financeiro", new Color(63, 137, 178), PagamentoView::new),
            new Modulo("Setores", "SE", "Organização da clínica", new Color(118, 129, 149), SetorView::new),
            new Modulo("Funcionários", "FU", "Equipe e veterinários", new Color(157, 109, 185), FuncionarioView::new),
            new Modulo(
                    "Relatórios",
                    "RE",
                    "Indicadores e análises da clínica",
                    new Color(15, 145, 133),
                    RelatorioView::new
            )
    );

    private record Modulo(String nome, String sigla, String descricao,
                          Color cor, Supplier<JFrame> abrir) {
        boolean disponivel() {
            return abrir != null;
        }
    }

    public MainView() {
        setTitle("PetVida — Sistema de Gestão Veterinária");
        setSize(1360, 840);
        setMinimumSize(new Dimension(1060, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(criarEstrutura());
    }

    private JPanel criarEstrutura() {
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(FUNDO);
        raiz.add(criarMenuLateral(), BorderLayout.WEST);

        // CardLayout faz a troca de modulos sem abrir novas janelas.
        paginaInicial = criarConteudo();
        areaDeTrabalho.setBackground(FUNDO);
        areaDeTrabalho.add(paginaInicial, TELA_INICIO);
        raiz.add(areaDeTrabalho, BorderLayout.CENTER);
        return raiz;
    }

    private JPanel criarMenuLateral() {
        JPanel lateral = new JPanel(new BorderLayout());
        lateral.setBackground(AZUL_ESCURO);
        lateral.setPreferredSize(new Dimension(242, 800));

        JPanel identidade = new JPanel(new BorderLayout(12, 0));
        identidade.setBackground(AZUL_ESCURO);
        identidade.setBorder(new EmptyBorder(29, 20, 26, 18));

        JLabel simbolo = new JLabel(new LogoIcon(48));
        identidade.add(simbolo, BorderLayout.WEST);

        JPanel marca = new JPanel();
        marca.setBackground(AZUL_ESCURO);
        marca.setLayout(new BoxLayout(marca, BoxLayout.Y_AXIS));
        marca.add(texto("PetVida", 22, Font.BOLD, BRANCO));
        marca.add(Box.createVerticalStrut(3));
        marca.add(texto("Gestão Veterinária", 11, Font.PLAIN,
                new Color(167, 189, 204)));
        identidade.add(marca, BorderLayout.CENTER);
        lateral.add(identidade, BorderLayout.NORTH);

        JPanel navegacao = new JPanel();
        navegacao.setBackground(AZUL_ESCURO);
        navegacao.setLayout(new BoxLayout(navegacao, BoxLayout.Y_AXIS));
        navegacao.setBorder(new EmptyBorder(8, 12, 12, 12));

        JLabel tituloMenu = texto("NAVEGAÇÃO", 11, Font.BOLD,
                new Color(145, 167, 188));
        tituloMenu.setBorder(new EmptyBorder(0, 10, 13, 0));
        tituloMenu.setAlignmentX(Component.LEFT_ALIGNMENT);
        navegacao.add(tituloMenu);

        botaoInicio = botaoMenu("⌂    Visão geral", true, true);
        botaoInicio.addActionListener(e -> mostrarInicio());
        navegacao.add(botaoInicio);
        navegacao.add(Box.createVerticalStrut(15));

        JLabel tituloModulos = texto("MÓDULOS", 11, Font.BOLD,
                new Color(145, 167, 188));
        tituloModulos.setBorder(new EmptyBorder(0, 10, 11, 0));
        tituloModulos.setAlignmentX(Component.LEFT_ALIGNMENT);
        navegacao.add(tituloModulos);

        for (Modulo modulo : modulos) {
            JButton botao = botaoMenu("  " + modulo.nome(), false,
                    modulo.disponivel());
            if (modulo.disponivel()) {
                botao.addActionListener(e -> abrirModulo(modulo));
            }
            botoesDeNavegacao.put(modulo.nome(), botao);
            navegacao.add(botao);
            navegacao.add(Box.createVerticalStrut(4));
        }

        JScrollPane rolagem = new JScrollPane(navegacao);
        rolagem.setBorder(null);
        rolagem.setOpaque(false);
        rolagem.getViewport().setBackground(AZUL_ESCURO);
        rolagem.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        rolagem.getVerticalScrollBar().setUnitIncrement(18);
        lateral.add(rolagem, BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout(0, 12));
        inferior.setBackground(AZUL_ESCURO);
        inferior.setBorder(new EmptyBorder(14, 20, 22, 20));
        JLabel legenda = texto("PETVIDA  •  APLICATIVO DESKTOP", 10,
                Font.BOLD, new Color(147, 174, 189));
        inferior.add(legenda, BorderLayout.NORTH);
        JButton sair = new JButton("Sair do sistema");
        sair.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sair.setForeground(BRANCO);
        sair.setBackground(AZUL_MENU);
        sair.setFocusPainted(false);
        sair.putClientProperty("JButton.buttonType", "roundRect");
        sair.setPreferredSize(new Dimension(198, 39));
        sair.addActionListener(e -> confirmarSaida());
        inferior.add(sair, BorderLayout.SOUTH);
        lateral.add(inferior, BorderLayout.SOUTH);

        return lateral;
    }

    private JButton botaoMenu(String legenda, boolean selecionado,
                               boolean habilitado) {
        JButton botao = new JButton(legenda);
        botao.setFont(new Font("Segoe UI",
                selecionado ? Font.BOLD : Font.PLAIN, 14));
        botao.setForeground(habilitado ? BRANCO : new Color(111, 135, 153));
        botao.setBackground(selecionado ? VERDE : AZUL_ESCURO);
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(11, 14, 11, 8));
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 41));
        botao.setAlignmentX(Component.LEFT_ALIGNMENT);
        botao.putClientProperty("JButton.buttonType", "roundRect");
        botao.putClientProperty("petvida.selecionado", selecionado);
        botao.setEnabled(habilitado);

        if (habilitado) {
            botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            botao.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    if (!Boolean.TRUE.equals(
                            botao.getClientProperty("petvida.selecionado"))) {
                        botao.setBackground(AZUL_MENU);
                    }
                }
                @Override public void mouseExited(MouseEvent e) {
                    boolean ativo = Boolean.TRUE.equals(
                            botao.getClientProperty("petvida.selecionado"));
                    botao.setBackground(ativo ? VERDE : AZUL_ESCURO);
                }
            });
        }
        return botao;
    }

    // Destaca o modulo selecionado inclusive apos mover o mouse.
    private void selecionarNoMenu(String moduloAtivo) {
        atualizarBotaoSelecionado(botaoInicio, TELA_INICIO.equals(moduloAtivo));
        for (Map.Entry<String, JButton> item : botoesDeNavegacao.entrySet()) {
            atualizarBotaoSelecionado(item.getValue(),
                    item.getKey().equals(moduloAtivo));
        }
    }

    private void atualizarBotaoSelecionado(JButton botao, boolean ativo) {
        if (botao == null) return;
        botao.putClientProperty("petvida.selecionado", ativo);
        botao.setBackground(ativo ? VERDE : AZUL_ESCURO);
        botao.setForeground(BRANCO);
        botao.setFont(new Font("Segoe UI",
                ativo ? Font.BOLD : Font.PLAIN, 14));
    }

    private JScrollPane criarConteudo() {
        JPanel conteudo = new JPanel(new GridBagLayout());
        conteudo.setBackground(FUNDO);
        conteudo.setBorder(new EmptyBorder(27, 29, 22, 29));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.NORTHWEST;

        // Cabeçalho
        g.gridy = 0;
        g.insets = new Insets(0, 0, 23, 0);
        conteudo.add(criarCabecalho(), g);

        // Cartões informativos sem inventar indicadores do banco
        g.gridy = 1;
        g.insets = new Insets(0, 0, 25, 0);
        conteudo.add(criarResumo(), g);

        // Título da grade
        g.gridy = 2;
        g.insets = new Insets(0, 0, 14, 0);
        JPanel cabecalhoGrade = new JPanel(new BorderLayout());
        cabecalhoGrade.setOpaque(false);
        cabecalhoGrade.add(texto("Acesse os módulos", 19, Font.BOLD, TEXTO),
                BorderLayout.WEST);
        cabecalhoGrade.add(texto("Escolha uma opção para continuar", 12,
                Font.PLAIN, SECUNDARIO), BorderLayout.EAST);
        conteudo.add(cabecalhoGrade, g);

        // Grade de cartões de acesso
        g.gridy = 3;
        g.insets = new Insets(0, 0, 16, 0);
        JPanel grade = new JPanel(new GridLayout(3, 3, 15, 15));
        grade.setOpaque(false);
        grade.setPreferredSize(new Dimension(820, 450));
        for (Modulo modulo : modulos) {
            grade.add(criarCartaoModulo(modulo));
        }
        conteudo.add(grade, g);

        // Rodapé
        g.gridy = 4;
        g.insets = new Insets(3, 1, 0, 0);
        conteudo.add(texto("PetVida  •  Gestão integrada de clínica veterinária", 12,
                Font.PLAIN, SECUNDARIO), g);

        // Preenche espaço extra sem deslocar conteúdo para o centro
        g.gridy = 5;
        g.weighty = 1;
        g.fill = GridBagConstraints.BOTH;
        g.insets = new Insets(0, 0, 0, 0);
        conteudo.add(Box.createVerticalGlue(), g);

        JScrollPane scroll = new JScrollPane(conteudo);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(FUNDO);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        return scroll;
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout(14, 0));
        cabecalho.setOpaque(false);

        JPanel textoCabecalho = new JPanel();
        textoCabecalho.setOpaque(false);
        textoCabecalho.setLayout(new BoxLayout(textoCabecalho, BoxLayout.Y_AXIS));
        textoCabecalho.add(texto("Painel principal", 29, Font.BOLD, TEXTO));
        textoCabecalho.add(Box.createVerticalStrut(6));
        textoCabecalho.add(texto(
                "Bem-vindo ao PetVida. Gerencie a clínica em um só lugar.",
                14, Font.PLAIN, SECUNDARIO));
        cabecalho.add(textoCabecalho, BorderLayout.CENTER);

        JLabel etiqueta = texto("JAVA SWING  ·  MYSQL", 11,
                Font.BOLD, VERDE);
        etiqueta.setOpaque(true);
        etiqueta.setBackground(new Color(226, 245, 241));
        etiqueta.setBorder(new EmptyBorder(10, 14, 10, 14));
        cabecalho.add(etiqueta, BorderLayout.EAST);
        return cabecalho;
    }

    private JPanel criarResumo() {
        JPanel resumo = new JPanel(new GridLayout(1, 3, 15, 0));
        resumo.setOpaque(false);

        long ativos = modulos.stream().filter(Modulo::disponivel).count();
        resumo.add(criarIndicador("MÓDULOS DISPONÍVEIS",
                String.valueOf(ativos), "Acesso aos cadastros e serviços", VERDE));
        resumo.add(criarIndicador("ARQUITETURA",
                "MVC", "BO  ·  DAO  ·  DTO", new Color(63, 125, 190)));
        resumo.add(criarIndicador("BANCO DE DADOS",
                "MySQL", "Persistência dos registros", new Color(129, 102, 184)));
        return resumo;
    }

    private JPanel criarIndicador(String titulo, String principal,
                                  String descricao, Color cor) {
        JPanel cartao = new JPanel(new BorderLayout(3, 7));
        cartao.setBackground(BRANCO);
        cartao.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true),
                new EmptyBorder(14, 18, 14, 18)));

        JLabel topo = texto(titulo, 11, Font.BOLD, SECUNDARIO);
        JLabel destaque = texto(principal, 25, Font.BOLD, cor);
        JLabel nota = texto(descricao, 12, Font.PLAIN, SECUNDARIO);

        cartao.add(topo, BorderLayout.NORTH);
        cartao.add(destaque, BorderLayout.CENTER);
        cartao.add(nota, BorderLayout.SOUTH);
        return cartao;
    }

    private JButton criarCartaoModulo(Modulo modulo) {
        String corTexto = modulo.disponivel() ? "#213344" : "#8996A5";
        String textoBotao = "<html><div style='width:160px'>"
                + "<span style='color:" + corTexto + "; font-size:15px'><b>"
                + modulo.nome() + "</b></span><br>"
                + "<span style='color:#718092; font-size:11px'>"
                + modulo.descricao() + "</span></div></html>";

        JButton cartao = new JButton(textoBotao, new ModuloIcon(
                modulo.sigla(), modulo.cor(), 49));
        cartao.setHorizontalAlignment(SwingConstants.LEFT);
        cartao.setHorizontalTextPosition(SwingConstants.RIGHT);
        cartao.setIconTextGap(15);
        cartao.setBackground(modulo.disponivel() ? BRANCO :
                new Color(239, 243, 246));
        cartao.setFocusPainted(false);
        cartao.setOpaque(true);
        cartao.setContentAreaFilled(true);
        cartao.setBorder(bordaCartao(BORDA));
        cartao.setToolTipText(modulo.disponivel()
                ? "Abrir " + modulo.nome() : "Módulo em desenvolvimento");
        cartao.setEnabled(modulo.disponivel());

        if (modulo.disponivel()) {
            cartao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            cartao.addActionListener(e -> abrirModulo(modulo));
            cartao.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    cartao.setBackground(new Color(243, 250, 249));
                    cartao.setBorder(bordaCartao(modulo.cor()));
                }
                @Override public void mouseExited(MouseEvent e) {
                    cartao.setBackground(BRANCO);
                    cartao.setBorder(bordaCartao(BORDA));
                }
            });
        }
        return cartao;
    }

    private Border bordaCartao(Color cor) {
        return BorderFactory.createCompoundBorder(
                new LineBorder(cor, 1, true),
                new EmptyBorder(14, 14, 14, 10));
    }

    private JLabel texto(String valor, int tamanho, int estilo, Color cor) {
        JLabel label = new JLabel(valor);
        label.setFont(new Font("Segoe UI", estilo, tamanho));
        label.setForeground(cor);
        return label;
    }

    // Navegacao inteligente: a primeira visita cria a tela; as proximas
    // visitas reutilizam seus campos, filtros e selecoes.
    private void abrirModulo(Modulo modulo) {
        if (!modulo.disponivel()) return;

        try {
            if (!paineisAbertos.containsKey(modulo.nome())) {
                JFrame janela = modulo.abrir().get();
                JPanel painel = transformarJanelaEmPainel(modulo, janela);
                paineisAbertos.put(modulo.nome(), painel);
                janelasDeApoio.put(modulo.nome(), janela);
                areaDeTrabalho.add(painel, modulo.nome());
            }

            gerenciadorTelas.show(areaDeTrabalho, modulo.nome());
            selecionarNoMenu(modulo.nome());
            areaDeTrabalho.revalidate();
            areaDeTrabalho.repaint();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível abrir o módulo " + modulo.nome() + ".\n"
                            + ex.getMessage(),
                    "Erro ao abrir módulo", JOptionPane.ERROR_MESSAGE);
        }
    }

    // As telas atuais sao JFrame. Ao inves de reescrever os 9 formularios,
    // transferimos seu painel para o centro da MainView.
    //
    // A JFrame original permanece INVISIVEL em memoria para manter
    // compatibilidade com botoes que usam 'this' em JOptionPane/JDialog.
    private JPanel transformarJanelaEmPainel(Modulo modulo, JFrame janela) {
        if (janela == null) {
            throw new IllegalStateException("O módulo não retornou uma tela.");
        }

        janela.setVisible(false);
        janela.setLocationRelativeTo(this);

        Container conteudoOriginal = janela.getContentPane();

        // Padroniza automaticamente as tabelas de todos os módulos,
        // sem alterar modelos, dados, eventos ou componentes de formulário.
        centralizarTabelas(conteudoOriginal);
        corrigirAcentosVisiveis(conteudoOriginal);
        // Formata apenas a aparencia dos valores monetarios nas JTables.
        FormatadorMoedaTabelas.aplicar(conteudoOriginal);

        // Ajusta somente os modulos com formularios posicionados abaixo
        // das tabelas. O ajuste de Animais (ja aprovado) foi preservado.
        boolean expandirLargura = "Animais".equals(modulo.nome())
                || ALTURA_TABELAS.containsKey(modulo.nome());
        if ("Animais".equals(modulo.nome())) {
            adaptarTabelasDeAnimais(conteudoOriginal);
        } else {
            Integer alturaTabela = ALTURA_TABELAS.get(modulo.nome());
            if (alturaTabela != null) {
                adaptarTabelasComFormulario(conteudoOriginal, alturaTabela);
            }
        }

        janela.setContentPane(new JPanel(new BorderLayout()));

        int minimoLargura = Math.max(880, janela.getMinimumSize().width - 30);
        int minimoAltura = Math.max(560, janela.getMinimumSize().height - 50);

        PainelAdaptavel adaptador = new PainelAdaptavel(
                conteudoOriginal, minimoLargura, minimoAltura, expandirLargura);

        JScrollPane rolagem = new JScrollPane(adaptador);
        rolagem.setBorder(new LineBorder(BORDA, 1, true));
        rolagem.getViewport().setBackground(BRANCO);
        rolagem.getVerticalScrollBar().setUnitIncrement(28);
        rolagem.getHorizontalScrollBar().setUnitIncrement(24);
        rolagem.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        rolagem.getVerticalScrollBar().setBlockIncrement(160);

        JPanel painel = new JPanel(new BorderLayout(0, 12));
        painel.setBackground(FUNDO);
        painel.setBorder(new EmptyBorder(16, 20, 18, 20));
        painel.add(criarBarraModulo(modulo), BorderLayout.NORTH);

        // Se um modulo tiver JMenuBar, mantem a barra junto do formulario.
        JPanel formulario = new JPanel(new BorderLayout());
        formulario.setOpaque(false);
        JMenuBar menuDaJanela = janela.getJMenuBar();
        if (menuDaJanela != null) {
            janela.setJMenuBar(null);
            formulario.add(menuDaJanela, BorderLayout.NORTH);
        }
        formulario.add(rolagem, BorderLayout.CENTER);
        painel.add(formulario, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> rolagem.getVerticalScrollBar().setValue(0));
        return painel;
    }

    // Corrige somente textos da interface. Nao modifica valores do banco,
    // atributos DTO, textos digitados ou colunas usadas pelas consultas SQL.
    private static void corrigirAcentosVisiveis(Component componente) {
        if (componente instanceof JTable tabela) {
            for (int i = 0; i < tabela.getColumnModel().getColumnCount(); i++) {
                TableColumn coluna = tabela.getColumnModel().getColumn(i);
                if (coluna.getHeaderValue() instanceof String nome) {
                    coluna.setHeaderValue(corrigirAcentos(nome));
                }
            }
            if (tabela.getTableHeader() != null) {
                tabela.getTableHeader().repaint();
            }
        } else if (componente instanceof JLabel label) {
            label.setText(corrigirAcentos(label.getText()));
        } else if (componente instanceof AbstractButton botao) {
            botao.setText(corrigirAcentos(botao.getText()));
        }
        if (componente instanceof JTabbedPane abas) {
            for (int i = 0; i < abas.getTabCount(); i++) {
                abas.setTitleAt(i, corrigirAcentos(abas.getTitleAt(i)));
            }
        }
        if (componente instanceof Container conteudo) {
            for (Component filho : conteudo.getComponents()) {
                corrigirAcentosVisiveis(filho);
            }
        }
    }

    private static String corrigirAcentos(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        // Substituicoes focadas em termos de interface sem acentuacao.
        return texto.replace("Endereco", "Endereço")
                .replace("endereco", "endereço")
                .replace("ENDERECO", "ENDEREÇO")
                .replace("Codigo", "Código")
                .replace("codigo", "código")
                .replace("CODIGO", "CÓDIGO")
                .replace("Descricao", "Descrição")
                .replace("descricao", "descrição")
                .replace("DESCRICAO", "DESCRIÇÃO")
                .replace("Especie", "Espécie")
                .replace("Raca", "Raça");
    }

    // Apenas o modulo Animais: ocupa a largura inteira da tabela,
    // sem mudar modelos de dados, selecao, edicao nem renderizadores.
    private static void adaptarTabelasDeAnimais(Component componente) {
        if (componente instanceof JTable tabela) {
            tabela.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            tabela.setFillsViewportHeight(true);

            // A JTable normalmente pede cerca de 400 px de altura para a
            // area rolavel. Isso empurra o formulario para fora da janela.
            // Com 225 px de altura preferencial, a lista ainda pode rolar
            // internamente e o formulario ganha espaco no mesmo painel.
            // O BorderLayout distribui o espaco adicional para a tabela
            // quando a janela estiver suficientemente alta.
            Dimension areaPreferida = tabela.getPreferredScrollableViewportSize();
            tabela.setPreferredScrollableViewportSize(new Dimension(
                    Math.max(900, areaPreferida.width), 225));

            // Pesos iniciais das 8 colunas; a JTable redimensiona todos
            // os campos proporcionalmente quando a janela muda de tamanho.
            if (tabela.getColumnCount() == 8) {
                int[] larguras = {85, 150, 120, 190, 70, 150, 100, 180};
                for (int i = 0; i < larguras.length; i++) {
                    TableColumn coluna = tabela.getColumnModel().getColumn(i);
                    coluna.setPreferredWidth(larguras[i]);
                    coluna.setMinWidth(45);
                }
            }
        }

        if (componente instanceof Container container) {
            for (Component filho : container.getComponents()) {
                adaptarTabelasDeAnimais(filho);
            }
        }
    }

    // Tabelas compactas, com rolagem propria, para que os formularios dos
    // outros seis modulos fiquem visiveis sem abrir nova janela.
    // Nao modifica o TableModel, eventos, botoes nem as consultas SQL.
    private static void adaptarTabelasComFormulario(Component componente,
                                                     int alturaTabela) {
        if (componente instanceof JTable tabela) {
            // Usa toda a largura disponivel, evitando a faixa vazia e a
            // rolagem horizontal desnecessaria das telas antigas.
            tabela.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            tabela.setFillsViewportHeight(true);

            Dimension areaPreferida = tabela.getPreferredScrollableViewportSize();
            tabela.setPreferredScrollableViewportSize(new Dimension(
                    Math.max(880, areaPreferida.width), alturaTabela));

            // Algumas telas configuram um tamanho explicito no JScrollPane.
            // Reduzimos apenas a altura, preservando a largura e os componentes.
            JScrollPane rolagemTabela = (JScrollPane)
                    SwingUtilities.getAncestorOfClass(JScrollPane.class, tabela);
            if (rolagemTabela != null) {
                int alturaCabecalho = tabela.getTableHeader() == null
                        ? 0 : tabela.getTableHeader().getPreferredSize().height;
                int alturaMaxima = alturaTabela + alturaCabecalho + 12;
                Dimension preferido = rolagemTabela.getPreferredSize();
                if (preferido.height > alturaMaxima) {
                    rolagemTabela.setPreferredSize(new Dimension(
                            preferido.width, alturaMaxima));
                }
                rolagemTabela.setVerticalScrollBarPolicy(
                        ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
            }
        }

        if (componente instanceof Container container) {
            for (Component filho : container.getComponents()) {
                adaptarTabelasComFormulario(filho, alturaTabela);
            }
        }
    }

    // CENTRALIZAÇÃO DE TABELAS (PARA TODOS OS MÓDULOS)
    // Localiza JTables mesmo dentro de JScrollPane, JViewport, JTabbedPane etc.
    private static void centralizarTabelas(Component componente) {
        if (componente instanceof JTable tabela) {
            centralizarColunas(tabela);
        }

        if (componente instanceof Container container) {
            for (Component filho : container.getComponents()) {
                centralizarTabelas(filho);
            }
        }
    }

    private static void centralizarColunas(JTable tabela) {
        // Conserva o renderer original de cada coluna, incluindo cores,
        // seleção, máscaras de texto e renderizações personalizadas.
        for (int indice = 0; indice < tabela.getColumnCount(); indice++) {
            TableColumn coluna = tabela.getColumnModel().getColumn(indice);
            TableCellRenderer original = coluna.getCellRenderer();

            if (original == null) {
                original = tabela.getDefaultRenderer(tabela.getColumnClass(indice));
            }

            final TableCellRenderer rendererBase = original;
            coluna.setCellRenderer((tab, valor, selecionada, foco, linha, col) -> {
                Component visual = rendererBase.getTableCellRendererComponent(
                        tab, valor, selecionada, foco, linha, col);
                if (visual instanceof JLabel rotulo) {
                    rotulo.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (visual instanceof AbstractButton botao) {
                    botao.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (visual instanceof JTextField texto) {
                    texto.setHorizontalAlignment(JTextField.CENTER);
                }
                return visual;
            });
        }

        // Mantém a aparência do cabeçalho do tema (FlatLaf),
        // mudando apenas o alinhamento dos títulos das colunas.
        JTableHeader cabecalho = tabela.getTableHeader();
        if (cabecalho != null) {
            TableCellRenderer rendererCabecalho = cabecalho.getDefaultRenderer();
            cabecalho.setDefaultRenderer((tab, valor, selecionada, foco, linha, col) -> {
                Component visual = rendererCabecalho.getTableCellRendererComponent(
                        tab, valor, selecionada, foco, linha, col);
                if (visual instanceof JLabel rotulo) {
                    rotulo.setHorizontalAlignment(SwingConstants.CENTER);
                }
                return visual;
            });
        }

        // Um pouco mais de espaço vertical para facilitar a leitura.
        tabela.setRowHeight(Math.max(28, tabela.getRowHeight()));
    }

    private JPanel criarBarraModulo(Modulo modulo) {
        JPanel barra = new JPanel(new BorderLayout(12, 0));
        barra.setBackground(BRANCO);
        barra.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true),
                new EmptyBorder(10, 17, 10, 17)));

        JPanel identidade = new JPanel(new BorderLayout(12, 0));
        identidade.setOpaque(false);
        identidade.add(new JLabel(new ModuloIcon(
                modulo.sigla(), modulo.cor(), 43)), BorderLayout.WEST);

        JPanel titulos = new JPanel();
        titulos.setOpaque(false);
        titulos.setLayout(new BoxLayout(titulos, BoxLayout.Y_AXIS));
        titulos.add(texto("PETVIDA   /   " + modulo.nome().toUpperCase(),
                10, Font.BOLD, SECUNDARIO));
        titulos.add(Box.createVerticalStrut(3));
        titulos.add(texto(modulo.descricao(), 16, Font.BOLD, TEXTO));
        identidade.add(titulos, BorderLayout.CENTER);
        barra.add(identidade, BorderLayout.WEST);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acoes.setOpaque(false);

        JButton voltar = criarBotaoBarra("Visão geral", false);
        voltar.addActionListener(e -> mostrarInicio());

        JButton recarregar = criarBotaoBarra("Atualizar dados", true);
        recarregar.setToolTipText(
                "Reabre o modulo, consultando novamente o banco de dados");
        recarregar.addActionListener(e -> recarregarModulo(modulo));

        acoes.add(voltar);
        acoes.add(recarregar);
        barra.add(acoes, BorderLayout.EAST);
        return barra;
    }

    private JButton criarBotaoBarra(String titulo, boolean principal) {
        JButton botao = new JButton(titulo);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 12));
        botao.setFocusPainted(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.setBackground(principal ? VERDE : BRANCO);
        botao.setForeground(principal ? BRANCO : AZUL_ESCURO);
        botao.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(principal ? VERDE : BORDA, 1, true),
                new EmptyBorder(9, 13, 9, 13)));
        return botao;
    }

    // Atualizar recria APENAS o modulo atual. Os demais nao sao afetados.
    // Confirmacao evita perder alteracoes ainda nao salvas no formulario.
    private void recarregarModulo(Modulo modulo) {
        int opcao = JOptionPane.showConfirmDialog(this,
                "Atualizar os dados de " + modulo.nome() + "?\n"
                        + "Os campos preenchidos que não foram salvos serão limpos.",
                "Atualizar módulo", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (opcao != JOptionPane.YES_OPTION) return;

        try {
            // Primeiro cria o novo painel: se houver erro, o antigo permanece.
            JFrame novaJanela = modulo.abrir().get();
            JPanel novoPainel = transformarJanelaEmPainel(modulo, novaJanela);

            JPanel painelAnterior = paineisAbertos.put(modulo.nome(), novoPainel);
            JFrame janelaAnterior = janelasDeApoio.put(modulo.nome(), novaJanela);

            if (painelAnterior != null) {
                areaDeTrabalho.remove(painelAnterior);
            }
            if (janelaAnterior != null) {
                janelaAnterior.dispose();
            }

            areaDeTrabalho.add(novoPainel, modulo.nome());
            gerenciadorTelas.show(areaDeTrabalho, modulo.nome());
            selecionarNoMenu(modulo.nome());
            areaDeTrabalho.revalidate();
            areaDeTrabalho.repaint();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Falha ao atualizar " + modulo.nome() + ":\n"
                            + ex.getMessage(),
                    "Erro ao atualizar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarInicio() {
        gerenciadorTelas.show(areaDeTrabalho, TELA_INICIO);
        selecionarNoMenu(TELA_INICIO);
        if (paginaInicial != null) {
            SwingUtilities.invokeLater(() ->
                    paginaInicial.getVerticalScrollBar().setValue(0));
        }
    }

    // O Scrollable faz o formulario crescer para preencher a area disponivel,
    // mas permite barras de rolagem se o aplicativo estiver estreito.
    private static final class PainelAdaptavel extends JPanel implements Scrollable {
        private final int larguraMinima;
        private final int alturaMinima;
        private final boolean expandirLargura;

        PainelAdaptavel(Container conteudo, int larguraMinima,
                       int alturaMinima, boolean expandirLargura) {
            super(new BorderLayout());
            this.larguraMinima = larguraMinima;
            this.alturaMinima = alturaMinima;
            this.expandirLargura = expandirLargura;
            setBackground(BRANCO);
            add(conteudo, BorderLayout.CENTER);
        }

        @Override public Dimension getPreferredSize() {
            Dimension tamanho = super.getPreferredSize();
            return new Dimension(Math.max(larguraMinima, tamanho.width),
                    Math.max(alturaMinima, tamanho.height));
        }

        @Override public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override public int getScrollableUnitIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return 20;
        }

        @Override public int getScrollableBlockIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return orientation == SwingConstants.VERTICAL
                    ? Math.max(100, visibleRect.height - 60)
                    : Math.max(100, visibleRect.width - 60);
        }

        @Override public boolean getScrollableTracksViewportWidth() {
            if (!(getParent() instanceof JViewport vp)) return false;

            // Animais: usa toda a largura disponivel sem deixar area vazia
            // e evita a rolagem horizontal quando ha espaco suficiente.
            // Demais modulos conservam seu comportamento de antes.
            return vp.getWidth() >= (expandirLargura
                    ? larguraMinima : getPreferredSize().width);
        }

        @Override public boolean getScrollableTracksViewportHeight() {
            return getParent() instanceof JViewport vp
                    && vp.getHeight() >= getPreferredSize().height;
        }
    }

    private void confirmarSaida() {
        int escolha = JOptionPane.showConfirmDialog(this,
                "Deseja realmente sair do PetVida?",
                "Encerrar o sistema", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (escolha == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // Ícone desenhado em Java: dispensa imagens ou bibliotecas extras.
    private static final class ModuloIcon implements Icon {
        private final String sigla;
        private final Color cor;
        private final int tamanho;

        ModuloIcon(String sigla, Color cor, int tamanho) {
            this.sigla = sigla;
            this.cor = cor;
            this.tamanho = tamanho;
        }

        @Override public int getIconWidth() { return tamanho; }
        @Override public int getIconHeight() { return tamanho; }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(cor.getRed(), cor.getGreen(), cor.getBlue(), 30));
            g2.fill(new RoundRectangle2D.Double(x, y, tamanho, tamanho, 17, 17));
            g2.setColor(cor);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
            FontMetrics fm = g2.getFontMetrics();
            int largura = fm.stringWidth(sigla);
            int tx = x + (tamanho - largura) / 2;
            int ty = y + (tamanho + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(sigla, tx, ty);
            g2.dispose();
        }
    }

    private static final class LogoIcon implements Icon {
        private final int tamanho;
        LogoIcon(int tamanho) { this.tamanho = tamanho; }
        @Override public int getIconWidth() { return tamanho; }
        @Override public int getIconHeight() { return tamanho; }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(VERDE);
            g2.fillRoundRect(x, y, tamanho, tamanho, 15, 15);
            g2.setColor(BRANCO);
            // Patinha estilizada
            g2.fillOval(x + 13, y + 11, 7, 10);
            g2.fillOval(x + 22, y + 8, 7, 10);
            g2.fillOval(x + 31, y + 12, 7, 10);
            g2.fillOval(x + 9, y + 22, 7, 9);
            g2.fillOval(x + 15, y + 24, 23, 15);
            g2.dispose();
        }
    }
}