package br.com.petvida.bo;

import br.com.petvida.dao.CargoDAO;
import br.com.petvida.dto.CargoDTO;
import java.sql.SQLException;
import java.util.List;

public class CargoBO {

    private final CargoDAO cargoDAO;

    public CargoBO() {
        this.cargoDAO = new CargoDAO();
    }

    // listar cargos
    public List<CargoDTO> listarCargos()
            throws SQLException {

        return cargoDAO.listarCargos();
    }

    // buscar cargo
    public CargoDTO buscarPorCodigo(int codigo)
            throws SQLException {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "O código do cargo deve ser positivo."
            );
        }
        return cargoDAO.buscarPorCodigo(codigo);
    }
}