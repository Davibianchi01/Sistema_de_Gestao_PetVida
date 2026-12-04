package br.com.petvida.dto;

import java.math.BigDecimal;

public class ProcedimentoMaisRealizadoDTO {

    private int codigoProcedimento;
    private String nomeProcedimento;
    private int totalRegistros;
    private int quantidadeRealizada;
    private BigDecimal valorTotal;

    public ProcedimentoMaisRealizadoDTO() {
    }

    public ProcedimentoMaisRealizadoDTO(
            int codigoProcedimento,
            String nomeProcedimento,
            int totalRegistros,
            int quantidadeRealizada,
            BigDecimal valorTotal) {

        this.codigoProcedimento = codigoProcedimento;
        this.nomeProcedimento = nomeProcedimento;
        this.totalRegistros = totalRegistros;
        this.quantidadeRealizada = quantidadeRealizada;
        this.valorTotal = valorTotal;
    }

    public int getCodigoProcedimento() {
        return codigoProcedimento;
    }

    public void setCodigoProcedimento(int codigoProcedimento) {
        this.codigoProcedimento = codigoProcedimento;
    }

    public String getNomeProcedimento() {
        return nomeProcedimento;
    }

    public void setNomeProcedimento(String nomeProcedimento) {
        this.nomeProcedimento = nomeProcedimento;
    }

    public int getTotalRegistros() {
        return totalRegistros;
    }

    public void setTotalRegistros(int totalRegistros) {
        this.totalRegistros = totalRegistros;
    }

    public int getQuantidadeRealizada() {
        return quantidadeRealizada;
    }

    public void setQuantidadeRealizada(int quantidadeRealizada) {
        this.quantidadeRealizada = quantidadeRealizada;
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

        builder.append("ProcedimentoMaisRealizado [");
        builder.append("codigo=").append(codigoProcedimento);
        builder.append(", nome=").append(nomeProcedimento);
        builder.append(", registros=").append(totalRegistros);
        builder.append(", quantidade=").append(quantidadeRealizada);
        builder.append(", valorTotal=").append(valorTotal);
        builder.append("]");

        return builder.toString();
    }
}