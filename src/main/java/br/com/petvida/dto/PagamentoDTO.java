package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PagamentoDTO {
    private int codigo;
    private LocalDate dataPagamento;
    private BigDecimal valor;
    private String formaPagamento;
    private int codigoConsulta;

    public PagamentoDTO() { }

    public PagamentoDTO(int codigo, LocalDate dataPagamento, BigDecimal valor,
                        String formaPagamento, int codigoConsulta) {
        this.codigo = codigo;
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.codigoConsulta = codigoConsulta;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public LocalDate getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(LocalDate dataPagamento) { this.dataPagamento = dataPagamento; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }
    public int getCodigoConsulta() { return codigoConsulta; }
    public void setCodigoConsulta(int codigoConsulta) { this.codigoConsulta = codigoConsulta; }

    @Override
    public String toString() {
        return "Pagamento [codigo=" + codigo + ", consulta=" + codigoConsulta
                + ", data=" + dataPagamento + ", valor=" + valor
                + ", forma=" + formaPagamento + "]";
    }
}