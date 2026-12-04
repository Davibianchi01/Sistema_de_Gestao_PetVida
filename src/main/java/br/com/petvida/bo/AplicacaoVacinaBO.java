package br.com.petvida.bo;

import br.com.petvida.dao.AnimalDAO;
import br.com.petvida.dao.AplicacaoVacinaDAO;
import br.com.petvida.dao.VacinaDAO;
import br.com.petvida.dto.AplicacaoVacinaDTO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class AplicacaoVacinaBO {
    private final AplicacaoVacinaDAO dao = new AplicacaoVacinaDAO();
    private final AnimalDAO animalDAO = new AnimalDAO();
    private final VacinaDAO vacinaDAO = new VacinaDAO();

    public List<AplicacaoVacinaDTO> listarAplicacoes() throws SQLException {
        return dao.listarAplicacoes();
    }

    public List<AplicacaoVacinaDTO> listarPorAnimal(int codigoAnimal) throws SQLException {
        if (codigoAnimal <= 0) throw new IllegalArgumentException("Codigo do animal invalido.");
        return dao.listarPorAnimal(codigoAnimal);
    }

    public void cadastrarAplicacao(AplicacaoVacinaDTO a) throws SQLException {
        validarAplicacao(a);
        if (dao.buscar(a.getCodigoAnimal(), a.getCodigoVacina(), a.getDataAplicacao()) != null) {
            throw new IllegalArgumentException("Esta vacina ja foi registrada para este animal nesta data.");
        }
        dao.cadastrarAplicacao(a);
    }

    public boolean atualizarAplicacao(AplicacaoVacinaDTO original,
                                       AplicacaoVacinaDTO nova) throws SQLException {
        validarChave(original);
        validarAplicacao(nova);
        if (dao.buscar(original.getCodigoAnimal(), original.getCodigoVacina(),
                original.getDataAplicacao()) == null) {
            return false;
        }
        boolean mudouChave = original.getCodigoAnimal() != nova.getCodigoAnimal() ||
                original.getCodigoVacina() != nova.getCodigoVacina() ||
                !original.getDataAplicacao().equals(nova.getDataAplicacao());
        if (mudouChave && dao.buscar(nova.getCodigoAnimal(), nova.getCodigoVacina(),
                nova.getDataAplicacao()) != null) {
            throw new IllegalArgumentException("Ja existe aplicacao com esses dados.");
        }

        if (!mudouChave) return true;
        return dao.atualizarAplicacao(original, nova);
    }

    public boolean excluirAplicacao(AplicacaoVacinaDTO a) throws SQLException {
        validarChave(a);
        return dao.excluirAplicacao(a);
    }

    private void validarChave(AplicacaoVacinaDTO a) {
        if (a == null || a.getCodigoAnimal() <= 0 || a.getCodigoVacina() <= 0 ||
                a.getDataAplicacao() == null) {
            throw new IllegalArgumentException("Informe animal, vacina e data validos.");
        }
    }

    private void validarAplicacao(AplicacaoVacinaDTO a) throws SQLException {
        validarChave(a);
        if (a.getDataAplicacao().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de aplicacao nao pode ser futura.");
        }
        if (animalDAO.buscarPorCodigo(a.getCodigoAnimal()) == null) {
            throw new IllegalArgumentException("Animal nao encontrado no banco.");
        }
        if (vacinaDAO.buscarPorCodigo(a.getCodigoVacina()) == null) {
            throw new IllegalArgumentException("Vacina nao encontrada no banco.");
        }
    }
}