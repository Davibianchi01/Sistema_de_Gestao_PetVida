package br.com.petvida.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pagamento {

    // atributos
    private int codigo;
    private LocalDate dataPagamento;
    private BigDecimal valor;
    private String formaPagamento;
    private Consulta consulta;

    // construtores
    public Pagamento() {
    }

    public Pagamento(int codigo,
                     LocalDate dataPagamento,
                     BigDecimal valor,
                     String formaPagamento,
                     Consulta consulta) {

        this.codigo = codigo;
        setDataPagamento(dataPagamento);
        setValor(valor);
        setFormaPagamento(formaPagamento);
        setConsulta(consulta);
    }

    // getters e setters

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {

        if (dataPagamento == null ||
                dataPagamento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Data do pagamento invalida.");
        }

        this.dataPagamento = dataPagamento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {

        if (valor == null ||
                valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Valor do pagamento deve ser positivo.");
        }

        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {

        if (formaPagamento == null ||
                formaPagamento.isBlank()) {
            throw new IllegalArgumentException(
                    "Forma de pagamento obrigatoria.");
        }

        this.formaPagamento = formaPagamento;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {

        if (consulta == null) {
            throw new IllegalArgumentException(
                    "Consulta nao pode ser nula.");
        }

        this.consulta = consulta;
    }

    public String identificarPagamento() {

        return "Pagamento " + codigo
                + " | Consulta: " + consulta.getCodigo()
                + " | Valor: R$ " + valor
                + " | Forma: " + formaPagamento;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Pagamento [");
        builder.append("codigo=").append(codigo);
        builder.append(", dataPagamento=").append(dataPagamento);
        builder.append(", valor=").append(valor);
        builder.append(", formaPagamento=").append(formaPagamento);

        if (consulta != null) {
            builder.append(", consulta=")
                    .append(consulta.getCodigo());
        }

        builder.append("]");

        return builder.toString();
    }
}