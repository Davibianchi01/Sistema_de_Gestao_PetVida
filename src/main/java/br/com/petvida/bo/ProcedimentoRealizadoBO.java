package br.com.petvida.bo;

import br.com.petvida.dao.ConsultaDAO;
import br.com.petvida.dao.ProcedimentoDAO;
import br.com.petvida.dao.ProcedimentoRealizadoDAO;
import br.com.petvida.dto.ProcedimentoRealizadoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProcedimentoRealizadoBO {
    private final ProcedimentoRealizadoDAO dao = new ProcedimentoRealizadoDAO();
    private final ConsultaDAO consultaDAO = new ConsultaDAO();
    private final ProcedimentoDAO procedimentoDAO = new ProcedimentoDAO();
    private static final BigDecimal LIMITE = new BigDecimal("99999999.99");

    public List<ProcedimentoRealizadoDTO> listarRealizados() throws SQLException {
        return dao.listarRealizados();
    }

    public List<ProcedimentoRealizadoDTO> listarPorConsulta(int codigoConsulta) throws SQLException {
        validarCodigo(codigoConsulta);
        return dao.listarPorConsulta(codigoConsulta);
    }

    public ProcedimentoRealizadoDTO buscarPorCodigo(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.buscarPorCodigo(codigo);
    }

    public void cadastrarRealizado(ProcedimentoRealizadoDTO realizado) throws SQLException {
        validar(realizado);
        if (dao.buscarPorCodigo(realizado.getCodigo()) != null) {
            throw new IllegalArgumentException("Ja existe um realizado com esse codigo.");
        }
        dao.cadastrarRealizado(realizado);
    }

    public boolean atualizarRealizado(ProcedimentoRealizadoDTO realizado) throws SQLException {
        validar(realizado);
        return dao.atualizarRealizado(realizado);
    }

    public boolean excluirRealizado(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.excluirRealizado(codigo);
    }

    public BigDecimal calcularTotalProcedimentos(int codigoConsulta) throws SQLException {
        BigDecimal soma = BigDecimal.ZERO;
        for (ProcedimentoRealizadoDTO p : listarPorConsulta(codigoConsulta)) {
            soma = soma.add(p.calcularSubtotal());
        }
        return soma;
    }

    public BigDecimal calcularTotalComConsulta(int codigoConsulta) throws SQLException {
        validarCodigo(codigoConsulta);
        var consulta = consultaDAO.buscarPorCodigo(codigoConsulta);
        if (consulta == null) throw new IllegalArgumentException("Consulta nao encontrada.");
        BigDecimal base = consulta.getValor() == null ? BigDecimal.ZERO : consulta.getValor();
        return base.add(calcularTotalProcedimentos(codigoConsulta));
    }

    private void validarCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("Codigo deve ser maior que zero.");
    }

    private void validar(ProcedimentoRealizadoDTO r) throws SQLException {
        if (r == null) throw new IllegalArgumentException("Procedimento realizado nao pode ser nulo.");
        validarCodigo(r.getCodigo());
        validarCodigo(r.getCodigoConsulta());
        validarCodigo(r.getCodigoProcedimento());
        if (r.getQuantidade() <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        if (r.getValorUnitario() == null || r.getValorUnitario().compareTo(BigDecimal.ZERO) < 0 ||
                r.getValorUnitario().compareTo(LIMITE) > 0 || r.getValorUnitario().scale() > 2) {
            throw new IllegalArgumentException("Valor unitario invalido (duas casas, sem negativos).");
        }
        if (r.getObservacao() != null && r.getObservacao().length() > 255) {
            throw new IllegalArgumentException("Observacao deve ter ate 255 caracteres.");
        }
        if (consultaDAO.buscarPorCodigo(r.getCodigoConsulta()) == null) {
            throw new IllegalArgumentException("Consulta nao encontrada no MySQL.");
        }
        if (procedimentoDAO.buscarPorCodigo(r.getCodigoProcedimento()) == null) {
            throw new IllegalArgumentException("Procedimento nao encontrado no MySQL.");
        }
    }
}