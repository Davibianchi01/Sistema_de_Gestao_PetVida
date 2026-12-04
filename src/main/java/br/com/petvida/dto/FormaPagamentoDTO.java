package br.com.petvida.dto;

import java.math.BigDecimal;

public class FormaPagamentoDTO {

    private String formaPagamento;
    private int quantidade;
    private BigDecimal totalRecebido;

    public FormaPagamentoDTO() {
    }

    public FormaPagamentoDTO(String formaPagamento,
                             int quantidade,
                             BigDecimal totalRecebido) {

        this.formaPagamento = formaPagamento;
        this.quantidade = quantidade;
        this.totalRecebido = totalRecebido;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getTotalRecebido() {
        return totalRecebido;
    }

    public void setTotalRecebido(BigDecimal totalRecebido) {
        this.totalRecebido = totalRecebido;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("FormaPagamento [");
        builder.append("forma=").append(formaPagamento);
        builder.append(", quantidade=").append(quantidade);
        builder.append(", totalRecebido=").append(totalRecebido);
        builder.append("]");

        return builder.toString();
    }
}