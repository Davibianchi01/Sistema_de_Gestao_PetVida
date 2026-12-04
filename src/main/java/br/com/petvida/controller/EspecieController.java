package br.com.petvida.controller;

import br.com.petvida.bo.EspecieBO;
import br.com.petvida.dto.EspecieDTO;
import java.sql.SQLException;
import java.util.List;

public class EspecieController {
    private final EspecieBO bo = new EspecieBO();

    public List<EspecieDTO> listarEspecies() throws SQLException {
        return bo.listarEspecies();
    }

    public EspecieDTO buscarPorCodigo(int codigo) throws SQLException {
        return bo.buscarPorCodigo(codigo);
    }
}