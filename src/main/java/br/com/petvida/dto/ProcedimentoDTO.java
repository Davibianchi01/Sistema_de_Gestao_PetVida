package br.com.petvida.dto;

import java.math.BigDecimal;

public class ProcedimentoDTO {
    private int codigo;
    private String nome;
    private String descricao;
    private BigDecimal valorPadrao;

    public ProcedimentoDTO() {}

    public ProcedimentoDTO(int codigo, String nome, String descricao, BigDecimal valorPadrao) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.valorPadrao = valorPadrao;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public BigDecimal getValorPadrao() { return valorPadrao; }
    public void setValorPadrao(BigDecimal valorPadrao) { this.valorPadrao = valorPadrao; }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}