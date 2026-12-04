package br.com.petvida.controller;

import br.com.petvida.bo.ConsultaBO;
import br.com.petvida.dto.ConsultaDTO;
import java.sql.SQLException;
import java.util.List;

public class ConsultaController {

    private final ConsultaBO consultaBO =
            new ConsultaBO();

    // listar
    public List<ConsultaDTO> listarConsultas()
            throws SQLException {

        return consultaBO.listarConsultas();
    }

    // buscar
    public ConsultaDTO buscarPorCodigo(int codigo)
            throws SQLException {

        return consultaBO.buscarPorCodigo(codigo);
    }

    // cadastrar
    public void cadastrarConsulta(ConsultaDTO consulta)
            throws SQLException {

        consultaBO.cadastrarConsulta(consulta);
    }

    // atualizar
    public boolean atualizarConsulta(ConsultaDTO consulta)
            throws SQLException {

        return consultaBO.atualizarConsulta(consulta);
    }

    // excluir
    public boolean excluirConsulta(int codigo)
            throws SQLException {

        return consultaBO.excluirConsulta(codigo);
    }
}