package br.com.petvida.bo;

import br.com.petvida.dao.HistoricoAnimalDAO;
import br.com.petvida.dto.HistoricoConsultaDTO;
import br.com.petvida.dto.HistoricoVacinaDTO;
import br.com.petvida.dto.HistoricoProcedimentoDTO;
import java.sql.SQLException;
import java.util.List;

public class HistoricoAnimalBO {

    private final HistoricoAnimalDAO historicoDAO;

    // construtores
    public HistoricoAnimalBO() {
        this.historicoDAO = new HistoricoAnimalDAO();
    }

    // validacao
    private void validarCodigo(int codigoAnimal) {

        if (codigoAnimal <= 0) {
            throw new IllegalArgumentException(
                    "Codigo do animal deve ser maior que zero.");
        }
    }

    // listar consultas
    public List<HistoricoConsultaDTO> listarConsultas(
            int codigoAnimal) throws SQLException {

        validarCodigo(codigoAnimal);
        return historicoDAO.listarConsultas(codigoAnimal);
    }

    // listar vacinas
    public List<HistoricoVacinaDTO> listarVacinas(
            int codigoAnimal) throws SQLException {

        validarCodigo(codigoAnimal);
        return historicoDAO.listarVacinas(codigoAnimal);
    }

    // listar procedimentos
    public List<HistoricoProcedimentoDTO> listarProcedimentos(
            int codigoAnimal) throws SQLException {

        validarCodigo(codigoAnimal);
        return historicoDAO.listarProcedimentos(codigoAnimal);
    }
}