package br.com.petvida.bo;

import br.com.petvida.dao.ConsultaDAO;
import br.com.petvida.dao.PagamentoDAO;
import br.com.petvida.dto.PagamentoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class PagamentoBO {

    private final PagamentoDAO dao = new PagamentoDAO();
    private final ConsultaDAO consultaDAO = new ConsultaDAO();
    private static final BigDecimal LIMITE = new BigDecimal("99999999.99");

    public List<PagamentoDTO> listarPagamentos() throws SQLException {
        return dao.listarPagamentos();
    }

    public PagamentoDTO buscarPorCodigo(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.buscarPorCodigo(codigo);
    }

    public PagamentoDTO buscarPorConsulta(int codigoConsulta) throws SQLException {
        validarCodigo(codigoConsulta);
        return dao.buscarPorConsulta(codigoConsulta);
    }

    public BigDecimal calcularTotalAtendimento(int codigoConsulta) throws SQLException {
        validarCodigo(codigoConsulta);
        BigDecimal total = dao.calcularTotalAtendimento(codigoConsulta);
        if (total == null) throw new IllegalArgumentException("Consulta nao encontrada.");
        return total;
    }

    public void cadastrarPagamento(PagamentoDTO p) throws SQLException {
        validarPagamento(p);
        if (dao.buscarPorCodigo(p.getCodigo()) != null) {
            throw new IllegalArgumentException("Ja existe pagamento com esse codigo.");
        }
        if (dao.buscarPorConsulta(p.getCodigoConsulta()) != null) {
            throw new IllegalArgumentException("Esta consulta ja possui pagamento cadastrado.");
        }
        dao.cadastrarPagamento(p);
    }

    public boolean atualizarPagamento(PagamentoDTO p) throws SQLException {
        validarPagamento(p);
        if (dao.buscarPorCodigo(p.getCodigo()) == null) return false;
        PagamentoDTO outro = dao.buscarPorConsulta(p.getCodigoConsulta());
        if (outro != null && outro.getCodigo() != p.getCodigo()) {
            throw new IllegalArgumentException("Esta consulta ja possui outro pagamento.");
        }
        return dao.atualizarPagamento(p);
    }

    public boolean excluirPagamento(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.excluirPagamento(codigo);
    }

    private void validarCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("Codigo deve ser maior que zero.");
    }

    private void validarPagamento(PagamentoDTO p) throws SQLException {
        if (p == null) throw new IllegalArgumentException("Pagamento nao pode ser nulo.");
        validarCodigo(p.getCodigo());
        validarCodigo(p.getCodigoConsulta());
        if (p.getDataPagamento() == null) {
            throw new IllegalArgumentException("Data do pagamento e obrigatoria.");
        }
        if (p.getValor() == null || p.getValor().compareTo(BigDecimal.ZERO) <= 0 ||
                p.getValor().compareTo(LIMITE) > 0 || p.getValor().scale() > 2) {
            throw new IllegalArgumentException("Valor deve ser positivo, ate 99999999.99 e com 2 casas decimais.");
        }
        if (p.getFormaPagamento() == null || p.getFormaPagamento().isBlank() ||
                p.getFormaPagamento().length() > 30) {
            throw new IllegalArgumentException("Forma de pagamento obrigatoria (maximo 30 caracteres).");
        }
        if (consultaDAO.buscarPorCodigo(p.getCodigoConsulta()) == null) {
            throw new IllegalArgumentException("Consulta nao encontrada no MySQL.");
        }
    }
}