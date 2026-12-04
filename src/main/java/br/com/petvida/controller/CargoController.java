package br.com.petvida.controller;

import br.com.petvida.bo.CargoBO;
import br.com.petvida.dto.CargoDTO;
import java.sql.SQLException;
import java.util.List;

public class CargoController {

    private final CargoBO cargoBO;

    public CargoController() {
        this.cargoBO = new CargoBO();
    }

    // listar cargos
    public List<CargoDTO> listarCargos()
            throws SQLException {

        return cargoBO.listarCargos();
    }

    // buscar cargo por codigo
    public CargoDTO buscarPorCodigo(int codigo)
            throws SQLException {

        return cargoBO.buscarPorCodigo(codigo);
    }
}