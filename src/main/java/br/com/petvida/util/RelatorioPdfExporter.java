package br.com.petvida.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

// Gera relatórios em PDF, independentes do Swing e sem modificar o banco.
// Recebe uma cópia dos dados que a tela já consultou.
// Não inclua arquivos de fontes no projeto: utiliza fontes instaladas no SO.

public final class RelatorioPdfExporter {

    private static final Color AZUL = new Color(23, 42, 62);
    private static final Color VERDE = new Color(15, 145, 133);
    private static final Color CINZA = new Color(90, 109, 124);
    private static final Color FUNDO_ZEBRA = new Color(244, 248, 250);
    private static final Color LINHA = new Color(222, 230, 237);
    private static final float MARGEM = 38f;
    private static final float TEXTO = 9f;
    private static final float ALTURA_LINHA = 12f;
    private static final DateTimeFormatter EMISSAO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm", Locale.forLanguageTag("pt-BR"));

    private RelatorioPdfExporter() { }

    public static void exportar(Path arquivo, String titulo, String filtros,
                                 String observacao, List<String> colunas,
                                 List<List<String>> linhas) throws IOException {
        if (arquivo == null || colunas == null || colunas.isEmpty() || linhas == null) {
            throw new IllegalArgumentException("Arquivo ou dados do relatório inválidos.");
        }

        // A4 na horizontal para relatórios com muitas colunas.
        PDRectangle tamanho = colunas.size() > 4
                ? new PDRectangle(PDRectangle.A4.getHeight(), PDRectangle.A4.getWidth())
                : PDRectangle.A4;

        try (PDDocument documento = new PDDocument()) {
            PDFont normal = carregarFonte(documento, false);
            PDFont negrito = carregarFonte(documento, true);
            PDDocumentInformation info = documento.getDocumentInformation();
            info.setTitle("PetVida - " + titulo);
            info.setAuthor("PetVida - Sistema de Gestão Veterinária");
            info.setSubject("Relatório gerado pelo sistema PetVida");

            final float larguraUtil = tamanho.getWidth() - 2 * MARGEM;
            final float[] larguras = calcularLarguras(colunas, linhas, larguraUtil, normal);

            int numeroPagina = 0;
            PDPage pagina = null;
            PDPageContentStream fluxo = null;
            float y = 0;

            try {
                for (int linha = 0; linha < Math.max(linhas.size(), 1); linha++) {
                    boolean existeLinha = linha < linhas.size();
                    List<String> valores = existeLinha ? linhas.get(linha)
                            : List.of("Nenhum registro encontrado.");

                    // O conteúdo é dividido em linhas por célula, preservando textos longos.
                    List<List<String>> celulas = new ArrayList<>();
                    int linhasNecessarias = 1;
                    for (int coluna = 0; coluna < colunas.size(); coluna++) {
                        String valor = coluna < valores.size() ? valores.get(coluna) : "";
                        List<String> quebras = quebrar(
                                fonteSegura(normal, valor == null ? "" : valor),
                                normal, TEXTO, larguras[coluna] - 14);
                        celulas.add(quebras);
                        linhasNecessarias = Math.max(linhasNecessarias, quebras.size());
                    }
                    float altura = Math.max(28f, 10f + linhasNecessarias * ALTURA_LINHA);

                    if (fluxo == null || y - altura < 58f) {
                        if (fluxo != null) fluxo.close();
                        pagina = new PDPage(tamanho);
                        documento.addPage(pagina);
                        numeroPagina++;
                        fluxo = new PDPageContentStream(documento, pagina);
                        y = desenharCabecalho(fluxo, tamanho, normal, negrito,
                                titulo, filtros, observacao, numeroPagina, colunas, larguras);
                    }

                    desenharLinha(fluxo, MARGEM, y, larguras, altura,
                            celulas, normal, linha % 2 == 1);
                    y -= altura;
                }
            } finally {
                if (fluxo != null) fluxo.close();
            }

            documento.save(arquivo.toFile());
        }
    }

    private static float desenharCabecalho(
            PDPageContentStream fluxo, PDRectangle tamanho,
            PDFont normal, PDFont negrito, String titulo, String filtros,
            String observacao, int pagina, List<String> colunas, float[] larguras)
            throws IOException {
        float h = tamanho.getHeight();
        float w = tamanho.getWidth();

        preencher(fluxo, AZUL, 0, h - 105, w, 105);
        preencher(fluxo, VERDE, 0, h - 108, w, 3);
        escrever(fluxo, negrito, 11, Color.WHITE,
                "PETVIDA  |  SISTEMA DE GESTÃO VETERINÁRIA", MARGEM, h - 31);
        escrever(fluxo, negrito, 19, Color.WHITE,
                titulo == null ? "Relatório" : titulo, MARGEM, h - 62);
        escrever(fluxo, normal, 10, new Color(204, 224, 231),
                "Relatório gerado automaticamente a partir dos dados da clínica",
                MARGEM, h - 85);

        String emitido = "Emitido em " + LocalDateTime.now().format(EMISSAO);
        escrever(fluxo, normal, 9, CINZA, emitido, MARGEM, h - 132);
        escrever(fluxo, normal, 9, CINZA,
                filtros == null || filtros.isBlank() ? "Filtros: nenhum" : "Filtros: " + filtros,
                MARGEM, h - 150);
        if (observacao != null && !observacao.isBlank()) {
            List<String> nota = quebrar(fonteSegura(normal, "Nota: " + observacao),
                    normal, 8, w - 2 * MARGEM);
            escrever(fluxo, normal, 8, CINZA, nota.get(0), MARGEM, h - 166);
        }

        float topoTabela = h - 190;
        preencher(fluxo, AZUL, MARGEM, topoTabela - 35,
                w - 2 * MARGEM, 35);
        float x = MARGEM;
        for (int c = 0; c < colunas.size(); c++) {
            List<String> tituloColuna = quebrar(
                    fonteSegura(negrito, colunas.get(c)), negrito, 8, larguras[c] - 12);
            for (int i = 0; i < Math.min(2, tituloColuna.size()); i++) {
                escrever(fluxo, negrito, 8, Color.WHITE,
                        tituloColuna.get(i), x + 7, topoTabela - 14 - i * 10);
            }
            x += larguras[c];
        }

        escrever(fluxo, normal, 8, CINZA,
                "PetVida  •  Relatório informativo", MARGEM, 28);
        escrever(fluxo, normal, 8, CINZA,
                "Página " + pagina, w - MARGEM - 52, 28);
        return topoTabela - 35;
    }

    private static void desenharLinha(PDPageContentStream fluxo,
                                      float x0, float topo, float[] larguras,
                                      float altura, List<List<String>> celulas,
                                      PDFont normal, boolean zebra) throws IOException {
        float largura = 0;
        for (float col : larguras) largura += col;
        preencher(fluxo, zebra ? FUNDO_ZEBRA : Color.WHITE,
                x0, topo - altura, largura, altura);
        fluxo.setStrokingColor(LINHA);
        fluxo.setLineWidth(0.5f);
        fluxo.moveTo(x0, topo - altura);
        fluxo.lineTo(x0 + largura, topo - altura);
        fluxo.stroke();
        float x = x0;
        for (int c = 0; c < larguras.length; c++) {
            int k = 0;
            for (String texto : celulas.get(c)) {
                escrever(fluxo, normal, TEXTO, AZUL,
                        texto, x + 7, topo - 14 - ALTURA_LINHA * k);
                k++;
            }
            x += larguras[c];
        }
    }

    private static void preencher(PDPageContentStream fluxo, Color cor,
                                  float x, float y, float w, float h) throws IOException {
        fluxo.setNonStrokingColor(cor);
        fluxo.addRect(x, y, w, h);
        fluxo.fill();
    }

    private static void escrever(PDPageContentStream fluxo, PDFont fonte, float tamanho,
                                 Color cor, String texto, float x, float y) throws IOException {
        fluxo.beginText();
        fluxo.setNonStrokingColor(cor);
        fluxo.setFont(fonte, tamanho);
        fluxo.newLineAtOffset(x, y);
        fluxo.showText(fonteSegura(fonte, texto));
        fluxo.endText();
    }

    private static float[] calcularLarguras(List<String> colunas,
                                             List<List<String>> linhas,
                                             float largura, PDFont fonte) throws IOException {
        int n = colunas.size();
        float[] pesos = new float[n];
        float total = 0;
        for (int i = 0; i < n; i++) {
            float peso = Math.min(155, Math.max(65,
                    medir(fonte, colunas.get(i), 9) + 22));
            // Amostra de dados, sem permitir que um campo enorme consuma a tabela.
            for (int j = 0; j < Math.min(linhas.size(), 30); j++) {
                List<String> registro = linhas.get(j);
                if (i < registro.size() && registro.get(i) != null) {
                    String v = registro.get(i);
                    int comprimento = Math.min(v.length(), 24);
                    peso = Math.max(peso, Math.min(155, 25 + comprimento * 4.4f));
                }
            }
            pesos[i] = peso;
            total += peso;
        }
        float[] resultado = new float[n];
        for (int i = 0; i < n; i++) resultado[i] = largura * pesos[i] / total;
        return resultado;
    }

    private static List<String> quebrar(String texto, PDFont fonte,
                                        float tamanho, float largura) throws IOException {
        List<String> resultado = new ArrayList<>();
        String[] paragrafos = texto.replace("\r", "").split("\n", -1);
        for (String paragrafo : paragrafos) {
            if (paragrafo.isBlank()) {
                resultado.add("");
                continue;
            }
            String linha = "";
            for (String palavra : paragrafo.split("\\s+")) {
                String candidata = linha.isEmpty() ? palavra : linha + " " + palavra;
                if (medir(fonte, candidata, tamanho) <= largura) {
                    linha = candidata;
                } else {
                    if (!linha.isEmpty()) resultado.add(linha);
                    linha = "";
                    // Quebra também palavras ou códigos maiores do que a coluna.
                    String restante = palavra;
                    while (!restante.isEmpty() && medir(fonte, restante, tamanho) > largura) {
                        int corte = 1;
                        while (corte < restante.length() &&
                                medir(fonte, restante.substring(0, corte + 1), tamanho) <= largura) {
                            corte++;
                        }
                        resultado.add(restante.substring(0, corte));
                        restante = restante.substring(corte);
                    }
                    linha = restante;
                }
            }
            if (!linha.isEmpty()) resultado.add(linha);
        }
        return resultado.isEmpty() ? Arrays.asList("") : resultado;
    }

    private static float medir(PDFont fonte, String texto, float tamanho) throws IOException {
        return fonte.getStringWidth(fonteSegura(fonte, texto)) / 1000f * tamanho;
    }

    private static String fonteSegura(PDFont fonte, String texto) {
        if (texto == null) return "";
        StringBuilder resultado = new StringBuilder();
        texto.codePoints().forEach(cp -> {
            // Descarta controles incompatíveis com o fluxo PDF, exceto quebras.
            if (Character.isISOControl(cp) && cp != '\n') return;
            String caracter = new String(Character.toChars(cp));
            try {
                fonte.encode(caracter);
                resultado.append(caracter);
            } catch (Exception e) {
                resultado.append('?');
            }
        });
        return resultado.toString();
    }

    private static PDFont carregarFonte(PDDocument doc, boolean negrito)
            throws IOException {
        String windir = System.getenv("WINDIR");
        List<Path> candidatos = new ArrayList<>();
        if (windir != null) {
            candidatos.add(Path.of(windir, "Fonts", negrito ? "segoeuib.ttf" : "segoeui.ttf"));
            candidatos.add(Path.of(windir, "Fonts", negrito ? "arialbd.ttf" : "arial.ttf"));
        }
        candidatos.add(Path.of("/usr/share/fonts/truetype/dejavu/",
                negrito ? "DejaVuSans-Bold.ttf" : "DejaVuSans.ttf"));
        candidatos.add(Path.of("/Library/Fonts/",
                negrito ? "Arial Bold.ttf" : "Arial.ttf"));

        for (Path caminho : candidatos) {
            if (Files.isRegularFile(caminho)) {
                try { return PDType0Font.load(doc, caminho.toFile()); }
                catch (IOException | IllegalArgumentException ex) { /* tenta próxima */ }
            }
        }
        return new PDType1Font(negrito
                ? Standard14Fonts.FontName.HELVETICA_BOLD
                : Standard14Fonts.FontName.HELVETICA);
    }
}