package br.com.petvida.controller;

import br.com.petvida.bo.TutorBO;
import br.com.petvida.dto.TutorDTO;
import java.sql.SQLException;
import java.util.List;

public class TutorController {

    private final TutorBO tutorBO;

    public TutorController() {
        this.tutorBO = new TutorBO();
    }

    // listar tutores
    public List<TutorDTO> listarTutores()
            throws SQLException {

        return tutorBO.listarTutores();
    }

    // buscar tutor
    public TutorDTO buscarPorCpf(String cpf)
            throws SQLException {

        return tutorBO.buscarPorCpf(cpf);
    }

    // cadastrar tutor
    public void cadastrarTutor(TutorDTO tutor)
            throws SQLException {

        tutorBO.cadastrarTutor(tutor);
    }

    // atualizar tutor
    public boolean atualizarTutor(TutorDTO tutor)
            throws SQLException {

        return tutorBO.atualizarTutor(tutor);
    }

    // excluir tutor
    public boolean excluirTutor(String cpf)
            throws SQLException {

        return tutorBO.excluirTutor(cpf);
    }
}