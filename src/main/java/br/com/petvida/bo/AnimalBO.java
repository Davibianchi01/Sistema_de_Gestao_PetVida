package br.com.petvida.bo;

import br.com.petvida.dao.AnimalDAO;
import br.com.petvida.dao.TutorDAO;
import br.com.petvida.dto.AnimalDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class AnimalBO {

    private final AnimalDAO animalDAO;
    private final TutorDAO tutorDAO;

    public AnimalBO() {
        this.animalDAO = new AnimalDAO();
        this.tutorDAO = new TutorDAO();
    }

    // listar animais
    public List<AnimalDTO> listarAnimais()
            throws SQLException {

        return animalDAO.listarAnimais();
    }

    // buscar animal
    public AnimalDTO buscarPorCodigo(int codigo)
            throws SQLException {

        validarCodigo(codigo);
        return animalDAO.buscarPorCodigo(codigo);
    }

    // cadastrar animal
    public void cadastrarAnimal(AnimalDTO animal)
            throws SQLException {

        validarAnimal(animal);

        if (animalDAO.buscarPorCodigo(animal.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "Ja existe um animal com este codigo.");
        }

        animalDAO.cadastrarAnimal(animal);
    }

    // atualizar animal
    public boolean atualizarAnimal(AnimalDTO animal)
            throws SQLException {

        validarAnimal(animal);

        return animalDAO.atualizarAnimal(animal);
    }

    // excluir animal
    public boolean excluirAnimal(int codigo)
            throws SQLException {

        validarCodigo(codigo);

        return animalDAO.excluirAnimal(codigo);
    }

    private void validarCodigo(int codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "Codigo deve ser maior que zero.");
        }
    }

    // validor de dados do animal
    private void validarAnimal(AnimalDTO animal)
            throws SQLException {

        if (animal == null) {
            throw new IllegalArgumentException(
                    "Animal nao pode ser nulo.");
        }

        validarCodigo(animal.getCodigo());

        if (animal.getNome() == null ||
                animal.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "Nome do animal e obrigatorio.");
        }

        // Limites de tamanho usados nas colunas animal.nome,
        // animal.especie e animal.raca no MySQL.
        if (animal.getNome().length() > 100) {
            throw new IllegalArgumentException(
                    "Nome do animal deve ter no maximo 100 caracteres.");
        }

        if (animal.getEspecie() == null ||
                animal.getEspecie().isBlank()) {
            throw new IllegalArgumentException(
                    "Especie e obrigatoria.");
        }

        if (animal.getEspecie().length() > 50) {
            throw new IllegalArgumentException(
                    "Especie deve ter no maximo 50 caracteres.");
        }

        if (animal.getRaca() != null && animal.getRaca().length() > 50) {
            throw new IllegalArgumentException(
                    "Raca deve ter no maximo 50 caracteres.");
        }

        // A classificacao pode chegar pelo nome ou codigo.
        // O DAO confere se a raca realmente pertence a especie.
        if ((animal.getRaca() == null || animal.getRaca().isBlank())
                && animal.getCodigoRaca() == null) {
            throw new IllegalArgumentException(
                    "Selecione uma raca.");
        }
        if (animal.getCodigoEspecie() != null &&
                animal.getCodigoEspecie() <= 0) {
            throw new IllegalArgumentException(
                    "Codigo da especie invalido.");
        }
        if (animal.getCodigoRaca() != null &&
                animal.getCodigoRaca() <= 0) {
            throw new IllegalArgumentException(
                    "Codigo da raca invalido.");
        }

        if (animal.getSexo() == null ||
                (!animal.getSexo().equalsIgnoreCase("M") &&
                        !animal.getSexo().equalsIgnoreCase("F"))) {
            throw new IllegalArgumentException(
                    "Sexo deve ser M ou F.");
        }

        if (animal.getDataNascimento() == null ||
                animal.getDataNascimento().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Data de nascimento invalida.");
        }

        if (animal.getPeso() == null ||
                animal.getPeso().compareTo(BigDecimal.ZERO) <= 0 ||
                animal.getPeso().compareTo(
                        new BigDecimal("999.99")) > 0 ||
                animal.getPeso().scale() > 2) {
            throw new IllegalArgumentException(
                    "Peso deve estar entre 0.01 e 999.99, com ate 2 casas decimais.");
        }

        // validar tutor
        String cpf = animal.getCpfTutor();

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException(
                    "Selecione um tutor.");
        }

        if (!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
            throw new IllegalArgumentException(
                    "Formato do CPF do tutor invalido.");
        }

        if (tutorDAO.buscarPorCpf(cpf) == null) {
            throw new IllegalArgumentException(
                    "Tutor nao encontrado no banco de dados.");
        }
    }
}