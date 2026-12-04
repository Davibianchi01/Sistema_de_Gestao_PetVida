package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class HistoricoConsultaDTO {

    private int codigoConsulta;
    private LocalDate dataConsulta;
    private LocalTime horario;
    private String veterinario;
    private String diagnostico;
    private BigDecimal valor;

    public HistoricoConsultaDTO() {
    }

    public HistoricoConsultaDTO(int codigoConsulta,
                                LocalDate dataConsulta,
                                LocalTime horario,
                                String veterinario,
                                String diagnostico,
                                BigDecimal valor) {
        this.codigoConsulta = codigoConsulta;
        this.dataConsulta = dataConsulta;
        this.horario = horario;
        this.veterinario = veterinario;
        this.diagnostico = diagnostico;
        this.valor = valor;
    }

    public int getCodigoConsulta() {
        return codigoConsulta;
    }

    public void setCodigoConsulta(int codigoConsulta) {
        this.codigoConsulta = codigoConsulta;
    }

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(String veterinario) {
        this.veterinario = veterinario;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append("Consulta [");
        builder.append("codigo=").append(codigoConsulta);
        builder.append(", data=").append(dataConsulta);
        builder.append(", horario=").append(horario);
        builder.append(", veterinario=").append(veterinario);
        builder.append(", diagnostico=").append(diagnostico);
        builder.append(", valor=").append(valor);
        builder.append("]");

        return builder.toString();
    }
}