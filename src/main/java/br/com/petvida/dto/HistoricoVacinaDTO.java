package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class HistoricoVacinaDTO {

    private int codigoVacina;
    private String nomeVacina;
    private String fabricante;
    private LocalDate dataAplicacao;
    private BigDecimal valorReferencia;

    public HistoricoVacinaDTO() {
    }

    public HistoricoVacinaDTO(int codigoVacina,
                              String nomeVacina,
                              String fabricante,
                              LocalDate dataAplicacao,
                              BigDecimal valorReferencia) {
        this.codigoVacina = codigoVacina;
        this.nomeVacina = nomeVacina;
        this.fabricante = fabricante;
        this.dataAplicacao = dataAplicacao;
        this.valorReferencia = valorReferencia;
    }

    public int getCodigoVacina() {
        return codigoVacina;
    }

    public void setCodigoVacina(int codigoVacina) {
        this.codigoVacina = codigoVacina;
    }

    public String getNomeVacina() {
        return nomeVacina;
    }

    public void setNomeVacina(String nomeVacina) {
        this.nomeVacina = nomeVacina;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(LocalDate dataAplicacao) {
        this.dataAplicacao = dataAplicacao;
    }

    public BigDecimal getValorReferencia() {
        return valorReferencia;
    }

    public void setValorReferencia(BigDecimal valorReferencia) {
        this.valorReferencia = valorReferencia;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append("Vacina [");
        builder.append("codigo=").append(codigoVacina);
        builder.append(", nome=").append(nomeVacina);
        builder.append(", fabricante=").append(fabricante);
        builder.append(", dataAplicacao=").append(dataAplicacao);
        builder.append(", valorReferencia=").append(valorReferencia);
        builder.append("]");

        return builder.toString();
    }
}