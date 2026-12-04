package br.com.petvida.controller;

import br.com.petvida.bo.HistoricoAnimalBO;
import br.com.petvida.bo.RelatorioBO;
import br.com.petvida.dto.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

//  controlador de relatórios: utiliza a lógica e os DAOs já existentes

public class RelatorioController {
    private final RelatorioBO relatorioBO = new RelatorioBO();
    private final HistoricoAnimalBO historicoBO = new HistoricoAnimalBO();

    public List<AnimaisPorEspecieDTO> animaisPorEspecie() throws SQLException {
        return relatorioBO.listarAnimaisPorEspecie();
    }

    public List<AnimalMaisAtendidoDTO> animaisMaisAtendidos() throws SQLException {
        return relatorioBO.listarAnimaisMaisAtendidos();
    }

    public List<ConsultasVeterinarioDTO> consultasPorVeterinario() throws SQLException {
        return relatorioBO.listarConsultasPorVeterinario();
    }

    public List<ConsultasPeriodoDTO> consultasPorPeriodo(LocalDate inicio, LocalDate fim)
            throws SQLException {
        return relatorioBO.listarConsultasPorPeriodo(inicio, fim);
    }

    public List<ProcedimentoMaisRealizadoDTO> procedimentosMaisRealizados() throws SQLException {
        return relatorioBO.listarProcedimentosMaisRealizados();
    }

    public List<FaturamentoMensalDTO> faturamentoMensal() throws SQLException {
        return relatorioBO.listarFaturamentoMensal();
    }

    public List<FormaPagamentoDTO> formasPagamento() throws SQLException {
        return relatorioBO.listarFormasPagamento();
    }

    public List<PagamentoDetalhadoDTO> pagamentosDetalhados() throws SQLException {
        return relatorioBO.listarPagamentosDetalhados();
    }

    public List<HistoricoVacinaDTO> vacinasPorAnimal(int codigoAnimal) throws SQLException {
        return historicoBO.listarVacinas(codigoAnimal);
    }

    public ResumoGeral resumoGeral() throws SQLException {
        int animais = animaisPorEspecie().stream()
                .mapToInt(AnimaisPorEspecieDTO::getQuantidade).sum();
        int consultas = consultasPorVeterinario().stream()
                .mapToInt(ConsultasVeterinarioDTO::getTotalConsultas).sum();
        List<FaturamentoMensalDTO> faturamento = faturamentoMensal();
        int pagamentos = faturamento.stream()
                .mapToInt(FaturamentoMensalDTO::getQuantidadePagamentos).sum();
        BigDecimal recebido = relatorioBO.calcularFaturamentoTotal(faturamento);
        return new ResumoGeral(animais, consultas, pagamentos, recebido);
    }

    public record ResumoGeral(int animais, int consultas,
                              int pagamentos, BigDecimal totalRecebido) { }
}