package br.com.petvida.controller;

import br.com.petvida.bo.PagamentoBO;
import br.com.petvida.dto.PagamentoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class PagamentoController {
    private final PagamentoBO bo = new PagamentoBO();

    public List<PagamentoDTO> listarPagamentos() throws SQLException { return bo.listarPagamentos(); }
    public PagamentoDTO buscarPorCodigo(int codigo) throws SQLException { return bo.buscarPorCodigo(codigo); }
    public PagamentoDTO buscarPorConsulta(int codigoConsulta) throws SQLException {
        return bo.buscarPorConsulta(codigoConsulta);
    }
    public BigDecimal calcularTotalAtendimento(int codigoConsulta) throws SQLException {
        return bo.calcularTotalAtendimento(codigoConsulta);
    }
    public void cadastrarPagamento(PagamentoDTO p) throws SQLException { bo.cadastrarPagamento(p); }
    public boolean atualizarPagamento(PagamentoDTO p) throws SQLException { return bo.atualizarPagamento(p); }
    public boolean excluirPagamento(int codigo) throws SQLException { return bo.excluirPagamento(codigo); }
}