package br.com.petvida.controller;

import br.com.petvida.bo.AplicacaoVacinaBO;
import br.com.petvida.bo.VacinaBO;
import br.com.petvida.dto.AplicacaoVacinaDTO;
import br.com.petvida.dto.VacinaDTO;
import java.sql.SQLException;
import java.util.List;

public class VacinaController {
    private final VacinaBO vacinaBO = new VacinaBO();
    private final AplicacaoVacinaBO aplicacaoBO = new AplicacaoVacinaBO();

    // catalago
    public List<VacinaDTO> listarVacinas() throws SQLException {
        return vacinaBO.listarVacinas();
    }

    public VacinaDTO buscarPorCodigo(int codigo) throws SQLException {
        return vacinaBO.buscarPorCodigo(codigo);
    }

    public void cadastrarVacina(VacinaDTO vacina) throws SQLException {
        vacinaBO.cadastrarVacina(vacina);
    }

    public boolean atualizarVacina(VacinaDTO vacina) throws SQLException {
        return vacinaBO.atualizarVacina(vacina);
    }

    public boolean excluirVacina(int codigo) throws SQLException {
        return vacinaBO.excluirVacina(codigo);
    }

    // historico de vacinacao
    public List<AplicacaoVacinaDTO> listarAplicacoes() throws SQLException {
        return aplicacaoBO.listarAplicacoes();
    }

    public List<AplicacaoVacinaDTO> listarAplicacoesPorAnimal(int codigoAnimal)
            throws SQLException {
        return aplicacaoBO.listarPorAnimal(codigoAnimal);
    }

    public void cadastrarAplicacao(AplicacaoVacinaDTO aplicacao) throws SQLException {
        aplicacaoBO.cadastrarAplicacao(aplicacao);
    }

    public boolean atualizarAplicacao(AplicacaoVacinaDTO original,
                                       AplicacaoVacinaDTO nova) throws SQLException {
        return aplicacaoBO.atualizarAplicacao(original, nova);
    }

    public boolean excluirAplicacao(AplicacaoVacinaDTO aplicacao) throws SQLException {
        return aplicacaoBO.excluirAplicacao(aplicacao);
    }
}