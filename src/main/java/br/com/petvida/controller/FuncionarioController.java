package br.com.petvida.controller;

import br.com.petvida.bo.FuncionarioBO;
import br.com.petvida.dto.FuncionarioDTO;

import java.sql.SQLException;
import java.util.List;

public class FuncionarioController {

    private final FuncionarioBO bo =
            new FuncionarioBO();

    public List<FuncionarioDTO> listarFuncionarios()
            throws SQLException {
        return bo.listarFuncionarios();
    }

    public FuncionarioDTO buscarPorCodigo(int codigo)
            throws SQLException {
        return bo.buscarPorCodigo(codigo);
    }

    public void cadastrarFuncionario(FuncionarioDTO funcionario)
            throws SQLException {
        bo.cadastrarFuncionario(funcionario);
    }

    public boolean atualizarFuncionario(FuncionarioDTO funcionario)
            throws SQLException {
        return bo.atualizarFuncionario(funcionario);
    }

    public boolean excluirFuncionario(int codigo)
            throws SQLException {
        return bo.excluirFuncionario(codigo);
    }
}