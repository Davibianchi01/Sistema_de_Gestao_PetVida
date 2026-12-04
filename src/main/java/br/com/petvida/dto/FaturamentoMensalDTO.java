package br.com.petvida.dto;

import java.math.BigDecimal;

public class FaturamentoMensalDTO {

    private String mes;
    private int quantidadePagamentos;
    private BigDecimal faturamento;

    public FaturamentoMensalDTO() {
    }

    public FaturamentoMensalDTO(
            String mes,
            int quantidadePagamentos,
            BigDecimal faturamento) {

        this.mes = mes;
        this.quantidadePagamentos = quantidadePagamentos;
        this.faturamento = faturamento;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getQuantidadePagamentos() {
        return quantidadePagamentos;
    }

    public void setQuantidadePagamentos(int quantidadePagamentos) {
        this.quantidadePagamentos = quantidadePagamentos;
    }

    public BigDecimal getFaturamento() {
        return faturamento;
    }

    public void setFaturamento(BigDecimal faturamento) {
        this.faturamento = faturamento;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("FaturamentoMensal [");
        builder.append("mes=").append(mes);
        builder.append(", quantidadePagamentos=")
                .append(quantidadePagamentos);
        builder.append(", faturamento=")
                .append(faturamento);
        builder.append("]");

        return builder.toString();
    }
}