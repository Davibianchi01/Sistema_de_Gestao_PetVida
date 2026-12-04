package br.com.petvida.model;
import java.math.BigDecimal;

public class Vacina {

    private int codigo;
    private String nome;
    private String fabricante;
    private BigDecimal valor;

    // construtores
    public Vacina() {
    }

    public Vacina(int codigo, String nome,
                  String fabricante, BigDecimal valor) {

        this.codigo = codigo;
        this.nome = nome;
        this.fabricante = fabricante;
        setValor(valor);
    }

    // getters e setters

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {

        if (valor == null ||
                valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Valor da vacina invalido.");
        }

        this.valor = valor;
    }

    @Override

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Vacina [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append(", fabricante=").append(fabricante);
        builder.append(", valor=").append(valor);
        builder.append("]");
        return builder.toString();
    }
}