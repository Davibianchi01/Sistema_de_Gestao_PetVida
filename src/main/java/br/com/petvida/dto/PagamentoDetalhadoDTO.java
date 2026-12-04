package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PagamentoDetalhadoDTO {

    private int codigoPagamento;
    private LocalDate dataPagamento;
    private String nomeAnimal;
    private String nomeVeterinario;
    private int codigoConsulta;
    private BigDecimal valor;
    private String formaPagamento;

    public PagamentoDetalhadoDTO() {
    }

    public PagamentoDetalhadoDTO(
            int codigoPagamento,
            LocalDate dataPagamento,
            String nomeAnimal,
            String nomeVeterinario,
            int codigoConsulta,
            BigDecimal valor,
            String formaPagamento) {

        this.codigoPagamento = codigoPagamento;
        this.dataPagamento = dataPagamento;
        this.nomeAnimal = nomeAnimal;
        this.nomeVeterinario = nomeVeterinario;
        this.codigoConsulta = codigoConsulta;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
    }

    public int getCodigoPagamento() {
        return codigoPagamento;
    }

    public void setCodigoPagamento(int codigoPagamento) {
        this.codigoPagamento = codigoPagamento;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public void setNomeAnimal(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }

    public String getNomeVeterinario() {
        return nomeVeterinario;
    }

    public void setNomeVeterinario(String nomeVeterinario) {
        this.nomeVeterinario = nomeVeterinario;
    }

    public int getCodigoConsulta() {
        return codigoConsulta;
    }

    public void setCodigoConsulta(int codigoConsulta) {
        this.codigoConsulta = codigoConsulta;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Pagamento [");
        builder.append("codigo=").append(codigoPagamento);
        builder.append(", data=").append(dataPagamento);
        builder.append(", animal=").append(nomeAnimal);
        builder.append(", veterinario=").append(nomeVeterinario);
        builder.append(", consulta=").append(codigoConsulta);
        builder.append(", valor=").append(valor);
        builder.append(", forma=").append(formaPagamento);
        builder.append("]");

        return builder.toString();
    }
}