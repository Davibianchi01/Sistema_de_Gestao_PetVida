package br.com.petvida.bo;

import br.com.petvida.dao.VacinaDAO;
import br.com.petvida.dto.VacinaDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class VacinaBO {
    private final VacinaDAO dao = new VacinaDAO();
    private static final BigDecimal MAX_VALOR = new BigDecimal("99999999.99");

    public List<VacinaDTO> listarVacinas() throws SQLException {
        return dao.listarVacinas();
    }

    public VacinaDTO buscarPorCodigo(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.buscarPorCodigo(codigo);
    }

    public void cadastrarVacina(VacinaDTO vacina) throws SQLException {
        validar(vacina);
        if (dao.buscarPorCodigo(vacina.getCodigo()) != null) {
            throw new IllegalArgumentException("Ja existe vacina com este codigo.");
        }
        dao.cadastrarVacina(vacina);
    }

    public boolean atualizarVacina(VacinaDTO vacina) throws SQLException {
        validar(vacina);
        return dao.atualizarVacina(vacina);
    }

    public boolean excluirVacina(int codigo) throws SQLException {
        validarCodigo(codigo);
        return dao.excluirVacina(codigo);
    }

    private void validarCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("Codigo deve ser maior que zero.");
    }

    private void validar(VacinaDTO v) {
        if (v == null) throw new IllegalArgumentException("Vacina nao pode ser nula.");
        validarCodigo(v.getCodigo());
        if (v.getNome() == null || v.getNome().isBlank() || v.getNome().length() > 100) {
            throw new IllegalArgumentException("Nome obrigatorio (ate 100 caracteres).");
        }
        if (v.getFabricante() != null && v.getFabricante().length() > 100) {
            throw new IllegalArgumentException("Fabricante deve ter ate 100 caracteres.");
        }
        if (v.getValor() == null || v.getValor().compareTo(BigDecimal.ZERO) < 0 ||
                v.getValor().compareTo(MAX_VALOR) > 0 || v.getValor().scale() > 2) {
            throw new IllegalArgumentException("Valor invalido (0 a 99999999.99, ate duas casas decimais).");
        }
    }
}