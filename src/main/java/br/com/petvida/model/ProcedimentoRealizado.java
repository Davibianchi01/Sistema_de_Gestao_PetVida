package br.com.petvida.model;

import java.math.BigDecimal;

public class ProcedimentoRealizado {

    // atributos

    private int codigo;
    private Consulta consulta;
    private Procedimento procedimento;
    private int quantidade;
    private BigDecimal valorUnitario;
    private String observacao;

    // contrutores

    public ProcedimentoRealizado() {
    }

    public ProcedimentoRealizado(
            int codigo,
            Consulta consulta,
            Procedimento procedimento,
            int quantidade,
            BigDecimal valorUnitario,
            String observacao) {

        this.codigo = codigo;

        setProcedimento(procedimento);
        setQuantidade(quantidade);
        setValorUnitario(valorUnitario);
        this.observacao = observacao;
        setConsulta(consulta);
    }

    // getters e setters

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    // associar procedimento a consulta

    public void setConsulta(Consulta consulta) {

        if (consulta == null) {
            throw new IllegalArgumentException(
                    "Consulta nao pode ser nula.");
        }

        if (this.consulta != null &&
                this.consulta != consulta) {

            throw new IllegalStateException(
                    "Procedimento ja pertence a outra consulta.");
        }

        this.consulta = consulta;

        consulta.registrarProcedimentoRealizado(this);
    }

    public Procedimento getProcedimento() {
        return procedimento;
    }

    public void setProcedimento(Procedimento procedimento) {

        if (procedimento == null) {
            throw new IllegalArgumentException(
                    "Procedimento nao pode ser nulo.");
        }

        this.procedimento = procedimento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "Quantidade deve ser maior que zero.");
        }

        this.quantidade = quantidade;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {

        if (valorUnitario == null ||
                valorUnitario.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Valor unitario invalido.");
        }

        this.valorUnitario = valorUnitario;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    // calcular subtotal do procedimento

    public BigDecimal calcularSubtotal() {

        return valorUnitario.multiply(
                BigDecimal.valueOf(quantidade)
        );
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("ProcedimentoRealizado [");
        builder.append("codigo=").append(codigo);

        if (procedimento != null) {
            builder.append(", procedimento=")
                    .append(procedimento.getNome());
        }

        if (consulta != null) {
            builder.append(", consulta=")
                    .append(consulta.getCodigo());
        }

        builder.append(", quantidade=")
                .append(quantidade);

        builder.append(", valorUnitario=")
                .append(valorUnitario);

        if (valorUnitario != null && quantidade > 0) {
            builder.append(", subtotal=")
                    .append(calcularSubtotal());
        }

        builder.append(", observacao=")
                .append(observacao);

        builder.append("]");

        return builder.toString();
    }
}