package br.com.petvida.controller;

import br.com.petvida.bo.RacaBO;
import br.com.petvida.dto.RacaDTO;
import java.sql.SQLException;
import java.util.List;

public class RacaController {
    private final RacaBO bo = new RacaBO();

    public List<RacaDTO> listarRacasPorEspecie(int codigoEspecie) throws SQLException {
        return bo.listarRacasPorEspecie(codigoEspecie);
    }

    public RacaDTO buscarPorCodigo(int codigo) throws SQLException {
        return bo.buscarPorCodigo(codigo);
    }
}