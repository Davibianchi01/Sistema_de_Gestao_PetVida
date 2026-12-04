package br.com.petvida.bo;

import br.com.petvida.dao.TutorDAO;
import br.com.petvida.dto.TutorDTO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TutorBO {

    private final TutorDAO tutorDAO;

    public TutorBO() {
        this.tutorDAO = new TutorDAO();
    }

    public List<TutorDTO> listarTutores()
            throws SQLException {

        return tutorDAO.listarTutores();
    }

    public TutorDTO buscarPorCpf(String cpf)
            throws SQLException {

        validarCpf(cpf);

        return tutorDAO.buscarPorCpf(cpf);
    }

    public void cadastrarTutor(TutorDTO tutor)
            throws SQLException {

        // valida os dados do tutor
        validarTutor(tutor);

        // verifica se o CPF ja esta cadastrado
        if (tutorDAO.buscarPorCpf(tutor.getCpf()) != null) {

            throw new IllegalArgumentException(
                    "Ja existe um tutor cadastrado com este CPF."
            );
        }

        // envia os dados para o DAO
        tutorDAO.cadastrarTutor(tutor);
    }

    public boolean atualizarTutor(TutorDTO tutor)
            throws SQLException {

        validarTutor(tutor);

        return tutorDAO.atualizarTutor(tutor);
    }

    public boolean excluirTutor(String cpf)
            throws SQLException {

        validarCpf(cpf);

        return tutorDAO.excluirTutor(cpf);
    }

    private void validarCpf(String cpf) {

        if (cpf == null || cpf.isBlank()) {

            throw new IllegalArgumentException(
                    "CPF do tutor e obrigatorio."
            );
        }

        // verifica o formato 000.000.000-00
        if (!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {

            throw new IllegalArgumentException(
                    "CPF deve estar no formato 000.000.000-00."
            );
        }
    }

    private void validarTutor(TutorDTO tutor) {

        if (tutor == null) {

            throw new IllegalArgumentException(
                    "Tutor nao pode ser nulo."
            );
        }

        validarCpf(tutor.getCpf());

        if (tutor.getNome() == null ||
                tutor.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "Nome do tutor e obrigatorio."
            );
        }

        if (tutor.getNome().length() > 100) {

            throw new IllegalArgumentException(
                    "Nome deve ter no maximo 100 caracteres."
            );
        }

        if (tutor.getEndereco() != null &&
                tutor.getEndereco().length() > 150) {

            throw new IllegalArgumentException(
                    "Endereco deve ter no maximo 150 caracteres."
            );
        }

        if (tutor.getDataCadastro() != null &&
                tutor.getDataCadastro().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Data de cadastro não pode ser futura.");
        }

        if (tutor.getTelefone() != null &&
                tutor.getTelefone().length() > 20) {

            throw new IllegalArgumentException(
                    "Telefone deve ter no maximo 20 caracteres."
            );
        }
    }
}