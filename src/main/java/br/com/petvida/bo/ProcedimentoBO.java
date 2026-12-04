package br.com.petvida.bo;

import br.com.petvida.dao.ProcedimentoDAO;
import br.com.petvida.dto.ProcedimentoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProcedimentoBO {
    private final ProcedimentoDAO dao = new ProcedimentoDAO();
    private static final BigDecimal LIMITE = new BigDecimal("99999999.99");

    public List<ProcedimentoDTO> listarProcedimentos() throws SQLException {
        return dao.listarProcedimentos();
    }

    public ProcedimentoDTO buscarPorCodigo(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.buscarPorCodigo(codigo);
    }

    // o codigo e gerado pelo MySQL (AUTO_INCREMENT).
    public int cadastrarProcedimento(ProcedimentoDTO procedimento) throws SQLException {
        validar(procedimento);
        if (procedimento.getCodigo() != 0) {
            throw new IllegalArgumentException("No cadastro, deixe o codigo automatico.");
        }
        return dao.cadastrarProcedimento(procedimento);
    }

    public boolean atualizarProcedimento(ProcedimentoDTO procedimento) throws SQLException {
        validar(procedimento);
        validarCodigo(procedimento.getCodigo());
        return dao.atualizarProcedimento(procedimento);
    }

    public boolean excluirProcedimento(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.excluirProcedimento(codigo);
    }

    private void validarCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("Codigo deve ser maior que zero.");
    }

    private void validar(ProcedimentoDTO p) {
        if (p == null) throw new IllegalArgumentException("Procedimento nao pode ser nulo.");
        if (p.getNome() == null || p.getNome().isBlank() || p.getNome().length() > 100) {
            throw new IllegalArgumentException("Nome obrigatorio, com ate 100 caracteres.");
        }
        if (p.getDescricao() != null && p.getDescricao().length() > 255) {
            throw new IllegalArgumentException("Descricao deve ter no maximo 255 caracteres.");
        }
        if (p.getValorPadrao() == null || p.getValorPadrao().compareTo(BigDecimal.ZERO) < 0 ||
                p.getValorPadrao().compareTo(LIMITE) > 0 || p.getValorPadrao().scale() > 2) {
            throw new IllegalArgumentException("Valor padrao invalido (0 a 99999999.99; duas casas).");
        }
    }
}