package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class ConsultaDTO {

    private int codigo;
    private LocalDate dataConsulta;
    private LocalTime horario;
    private int codigoAnimal;
    private int codigoVeterinario;
    private String diagnostico;
    private BigDecimal valor;

    public ConsultaDTO() {
    }

    public ConsultaDTO(int codigo,
                       LocalDate dataConsulta,
                       LocalTime horario,
                       int codigoAnimal,
                       int codigoVeterinario,
                       String diagnostico,
                       BigDecimal valor) {

        this.codigo = codigo;
        this.dataConsulta = dataConsulta;
        this.horario = horario;
        this.codigoAnimal = codigoAnimal;
        this.codigoVeterinario = codigoVeterinario;
        this.diagnostico = diagnostico;
        this.valor = valor;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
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

    public int getCodigoAnimal() {
        return codigoAnimal;
    }

    public void setCodigoAnimal(int codigoAnimal) {
        this.codigoAnimal = codigoAnimal;
    }

    public int getCodigoVeterinario() {
        return codigoVeterinario;
    }

    public void setCodigoVeterinario(int codigoVeterinario) {
        this.codigoVeterinario = codigoVeterinario;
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

        return "Consulta [codigo=" + codigo +
                ", data=" + dataConsulta +
                ", horario=" + horario +
                ", animal=" + codigoAnimal +
                ", veterinario=" + codigoVeterinario +
                ", diagnostico=" + diagnostico +
                ", valor=" + valor + "]";
    }
}