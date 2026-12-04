package br.com.petvida.dto;

import java.math.BigDecimal;

public class ProcedimentoRealizadoDTO {
    private int codigo;
    private int codigoConsulta;
    private int codigoProcedimento;
    private int quantidade;
    private BigDecimal valorUnitario;
    private String observacao;

    public ProcedimentoRealizadoDTO() {}

    public ProcedimentoRealizadoDTO(int codigo, int codigoConsulta,
                                   int codigoProcedimento, int quantidade,
                                   BigDecimal valorUnitario, String observacao) {
        this.codigo = codigo;
        this.codigoConsulta = codigoConsulta;
        this.codigoProcedimento = codigoProcedimento;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.observacao = observacao;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public int getCodigoConsulta() { return codigoConsulta; }
    public void setCodigoConsulta(int codigoConsulta) { this.codigoConsulta = codigoConsulta; }
    public int getCodigoProcedimento() { return codigoProcedimento; }
    public void setCodigoProcedimento(int codigoProcedimento) { this.codigoProcedimento = codigoProcedimento; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public BigDecimal calcularSubtotal() {
        if (valorUnitario == null) {
            throw new IllegalStateException("Valor unitario nao informado.");
        }
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}