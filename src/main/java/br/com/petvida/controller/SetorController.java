package br.com.petvida.controller;

import br.com.petvida.bo.SetorBO;
import br.com.petvida.dto.SetorDTO;
import java.sql.SQLException;
import java.util.List;

public class SetorController {

    private final SetorBO setorBO = new SetorBO();

    public List<SetorDTO> listarSetores()
            throws SQLException {
        return setorBO.listarSetores();
    }

    public SetorDTO buscarPorCodigo(int codigo)
            throws SQLException {
        return setorBO.buscarPorCodigo(codigo);
    }

    public void cadastrarSetor(SetorDTO setor)
            throws SQLException {
        setorBO.cadastrarSetor(setor);
    }

    public boolean atualizarSetor(SetorDTO setor)
            throws SQLException {
        return setorBO.atualizarSetor(setor);
    }

    public boolean excluirSetor(int codigo)
            throws SQLException {
        return setorBO.excluirSetor(codigo);
    }
}