package br.com.petvida.controller;

import br.com.petvida.bo.AnimalBO;
import br.com.petvida.dto.AnimalDTO;
import java.sql.SQLException;
import java.util.List;

public class AnimalController {

    private final AnimalBO animalBO;

    public AnimalController() {
        this.animalBO = new AnimalBO();
    }

    // listar animais
    public List<AnimalDTO> listarAnimais()
            throws SQLException {

        return animalBO.listarAnimais();
    }

    // buscar animal por codigo
    public AnimalDTO buscarPorCodigo(int codigo)
            throws SQLException {

        return animalBO.buscarPorCodigo(codigo);
    }

    // cadastrar animal
    public void cadastrarAnimal(AnimalDTO animal)
            throws SQLException {

        animalBO.cadastrarAnimal(animal);
    }

    // atualizar animal
    public boolean atualizarAnimal(AnimalDTO animal)
            throws SQLException {

        return animalBO.atualizarAnimal(animal);
    }

    // excluir animal
    public boolean excluirAnimal(int codigo)
            throws SQLException {

        return animalBO.excluirAnimal(codigo);
    }
}