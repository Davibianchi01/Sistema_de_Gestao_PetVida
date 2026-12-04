package br.com.petvida.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Consulta {

    // atributos
    private int codigo;
    private LocalDate dataConsulta;
    private LocalTime horario;
    private String diagnostico;
    private BigDecimal valor;
    private Animal animal;
    private Funcionario veterinario;

    // procedimentos realizados na consulta
    private final List<ProcedimentoRealizado> procedimentosRealizados =
            new ArrayList<>();

    // construtores
    public Consulta() {
    }

    public Consulta(int codigo,
                    LocalDate dataConsulta,
                    LocalTime horario,
                    Animal animal,
                    Funcionario veterinario,
                    String diagnostico,
                    BigDecimal valor) {

        this.codigo = codigo;
        this.dataConsulta = dataConsulta;
        this.horario = horario;

        setAnimal(animal);
        setVeterinario(veterinario);

        this.diagnostico = diagnostico;
        setValor(valor);
    }

    // getters e setters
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

        if (valor == null ||
                valor.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Valor da consulta invalido.");
        }

        this.valor = valor;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {

        if (animal == null) {

            throw new IllegalArgumentException(
                    "A consulta precisa de um animal.");
        }

        this.animal = animal;
    }

    public Funcionario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Funcionario veterinario) {

        if (veterinario == null ||
                !veterinario.ehVeterinario()) {

            throw new IllegalArgumentException(
                    "Funcionario precisa ser veterinario.");
        }

        this.veterinario = veterinario;
    }

    // registrar diagnostico
    public void registrarDiagnostico(String texto) {

        if (texto == null || texto.isBlank()) {

            throw new IllegalArgumentException(
                    "Diagnostico nao pode ser vazio.");
        }

        this.diagnostico = texto;
    }

    // adicionar procedimento
    public ProcedimentoRealizado adicionarProcedimento(
            int codigo,
            Procedimento procedimento,
            int quantidade,
            BigDecimal valorUnitario,
            String observacao) {

        // Cria um procedimento realiza e associa a esta consulta
        // A classe ProcedimentoRealizado deve registrar a associacao no construtor

        return new ProcedimentoRealizado(
                codigo,
                this,
                procedimento,
                quantidade,
                valorUnitario,
                observacao
        );
    }

    void registrarProcedimentoRealizado(
            ProcedimentoRealizado realizado) {

        // verifica se o procedimento e valido e pertence a esta consulta

        if (realizado == null ||
                realizado.getConsulta() != this) {

            throw new IllegalArgumentException(
                    "Procedimento nao pertence a consulta.");
        }

        // evita adicionar a mesma instancia mais de uma vez

        if (!procedimentosRealizados.contains(realizado)) {

            procedimentosRealizados.add(realizado);
        }
    }

    // listar procedimentos realizados

    public List<ProcedimentoRealizado>
    listarProcedimentosRealizados() {

        // Retorna uma lista nao modificavel,
        // protegendo a lista original.

        return List.copyOf(procedimentosRealizados);
    }

    // contar procedimento

    public int quantidadeProcedimentos() {

        return procedimentosRealizados.size();
    }

    // calcula o valor total dos procedimentos

    public BigDecimal calcularTotalProcedimentos() {

        BigDecimal total = BigDecimal.ZERO;

        for (ProcedimentoRealizado realizado :
                procedimentosRealizados) {

            total = total.add(
                    realizado.calcularSubtotal()
            );
        }

        return total;
    }

    // calcula o valor total da consulta

    public BigDecimal calcularValorTotal() {

        BigDecimal valorConsulta =
                valor != null ? valor : BigDecimal.ZERO;

        return valorConsulta.add(
                calcularTotalProcedimentos()
        );
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Consulta [");
        builder.append("codigo=").append(codigo);
        builder.append(", data=").append(dataConsulta);
        builder.append(", horario=").append(horario);
        builder.append(", diagnostico=").append(diagnostico);
        builder.append(", valor=").append(valor);

        if (animal != null) {
            builder.append(", animal=")
                    .append(animal.getNome());
        }
        if (veterinario != null) {
            builder.append(", veterinario=")
                    .append(veterinario.getNome());
        }

        builder.append(", quantidadeProcedimentos=")
                .append(quantidadeProcedimentos());
        builder.append(", totalProcedimentos=")
                .append(calcularTotalProcedimentos());
        builder.append(", valorTotal=")
                .append(calcularValorTotal());
        builder.append("]");
        return builder.toString();
    }
}