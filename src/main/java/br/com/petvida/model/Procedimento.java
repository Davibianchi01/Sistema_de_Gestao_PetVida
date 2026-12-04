package br.com.petvida.model;

import java.math.BigDecimal;

public class Procedimento {

    // atributos
    private int codigo;
    private String nome;
    private String descricao;
    private BigDecimal valorPadrao;

    // construtores
    public Procedimento() {
    }

    public Procedimento(int codigo, String nome,
                        String descricao, BigDecimal valorPadrao) {

        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        setValorPadrao(valorPadrao);
    }

    // getters e Setters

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValorPadrao() {
        return valorPadrao;
    }

    public void setValorPadrao(BigDecimal valorPadrao) {

        if (valorPadrao == null ||
                valorPadrao.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Valor do procedimento invalido.");
        }

        this.valorPadrao = valorPadrao;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Procedimento [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append(", descricao=").append(descricao);
        builder.append(", valorPadrao=").append(valorPadrao);
        builder.append("]");

        return builder.toString();
    }
}