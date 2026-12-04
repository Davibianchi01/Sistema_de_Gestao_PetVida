package br.com.petvida.controller;

import br.com.petvida.bo.ProcedimentoBO;
import br.com.petvida.bo.ProcedimentoRealizadoBO;
import br.com.petvida.dto.ProcedimentoDTO;
import br.com.petvida.dto.ProcedimentoRealizadoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProcedimentoController {
    private final ProcedimentoBO procedimentoBO = new ProcedimentoBO();
    private final ProcedimentoRealizadoBO realizadoBO = new ProcedimentoRealizadoBO();

    public List<ProcedimentoDTO> listarProcedimentos() throws SQLException {
        return procedimentoBO.listarProcedimentos();
    }
    public ProcedimentoDTO buscarProcedimento(int codigo) throws SQLException {
        return procedimentoBO.buscarPorCodigo(codigo);
    }
    public int cadastrarProcedimento(ProcedimentoDTO p) throws SQLException {
        return procedimentoBO.cadastrarProcedimento(p);
    }
    public boolean atualizarProcedimento(ProcedimentoDTO p) throws SQLException {
        return procedimentoBO.atualizarProcedimento(p);
    }
    public boolean excluirProcedimento(int codigo) throws SQLException {
        return procedimentoBO.excluirProcedimento(codigo);
    }

    public List<ProcedimentoRealizadoDTO> listarRealizados() throws SQLException {
        return realizadoBO.listarRealizados();
    }
    public List<ProcedimentoRealizadoDTO> listarPorConsulta(int codigoConsulta) throws SQLException {
        return realizadoBO.listarPorConsulta(codigoConsulta);
    }
    public ProcedimentoRealizadoDTO buscarRealizado(int codigo) throws SQLException {
        return realizadoBO.buscarPorCodigo(codigo);
    }
    public void cadastrarRealizado(ProcedimentoRealizadoDTO r) throws SQLException {
        realizadoBO.cadastrarRealizado(r);
    }
    public boolean atualizarRealizado(ProcedimentoRealizadoDTO r) throws SQLException {
        return realizadoBO.atualizarRealizado(r);
    }
    public boolean excluirRealizado(int codigo) throws SQLException {
        return realizadoBO.excluirRealizado(codigo);
    }
    public BigDecimal totalProcedimentos(int codigoConsulta) throws SQLException {
        return realizadoBO.calcularTotalProcedimentos(codigoConsulta);
    }
    public BigDecimal totalComConsulta(int codigoConsulta) throws SQLException {
        return realizadoBO.calcularTotalComConsulta(codigoConsulta);
    }
}