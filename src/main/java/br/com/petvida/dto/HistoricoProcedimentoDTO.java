package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class HistoricoProcedimentoDTO {

    private int codigoRegistro;
    private LocalDate dataConsulta;
    private String nomeProcedimento;
    private int quantidade;
    private BigDecimal valorUnitario;
    private String observacao;

    public HistoricoProcedimentoDTO() {
    }

    public HistoricoProcedimentoDTO(int codigoRegistro,
                                    LocalDate dataConsulta,
                                    String nomeProcedimento,
                                    int quantidade,
                                    BigDecimal valorUnitario,
                                    String observacao) {
        this.codigoRegistro = codigoRegistro;
        this.dataConsulta = dataConsulta;
        this.nomeProcedimento = nomeProcedimento;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.observacao = observacao;
    }

    public int getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(int codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getNomeProcedimento() {
        return nomeProcedimento;
    }

    public void setNomeProcedimento(String nomeProcedimento) {
        this.nomeProcedimento = nomeProcedimento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public BigDecimal calcularSubtotal() {
        if (valorUnitario == null) {
            return BigDecimal.ZERO;
        }

        return valorUnitario.multiply(
                BigDecimal.valueOf(quantidade));
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append("Procedimento [");
        builder.append("codigo=").append(codigoRegistro);
        builder.append(", data=").append(dataConsulta);
        builder.append(", nome=").append(nomeProcedimento);
        builder.append(", quantidade=").append(quantidade);
        builder.append(", valorUnitario=").append(valorUnitario);
        builder.append(", subtotal=").append(calcularSubtotal());
        builder.append(", observacao=").append(observacao);
        builder.append("]");

        return builder.toString();
    }
}