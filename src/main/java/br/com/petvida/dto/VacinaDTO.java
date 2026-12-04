package br.com.petvida.dto;

import java.math.BigDecimal;

public class VacinaDTO {
    private int codigo;
    private String nome;
    private String fabricante;
    private BigDecimal valor;

    public VacinaDTO() { }

    public VacinaDTO(int codigo, String nome, String fabricante, BigDecimal valor) {
        this.codigo = codigo;
        this.nome = nome;
        this.fabricante = fabricante;
        this.valor = valor;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}