package br.com.petvida.dto;

import java.math.BigDecimal;

public class ConsultasPeriodoDTO {

    private String mes;
    private int quantidadeConsultas;
    private BigDecimal valorTotal;

    public ConsultasPeriodoDTO() {
    }

    public ConsultasPeriodoDTO(String mes,
                               int quantidadeConsultas,
                               BigDecimal valorTotal) {

        this.mes = mes;
        this.quantidadeConsultas = quantidadeConsultas;
        this.valorTotal = valorTotal;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getQuantidadeConsultas() {
        return quantidadeConsultas;
    }

    public void setQuantidadeConsultas(int quantidadeConsultas) {
        this.quantidadeConsultas = quantidadeConsultas;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("ConsultasPeriodo [");
        builder.append("mes=").append(mes);
        builder.append(", quantidadeConsultas=")
                .append(quantidadeConsultas);
        builder.append(", valorTotal=").append(valorTotal);
        builder.append("]");

        return builder.toString();
    }
}