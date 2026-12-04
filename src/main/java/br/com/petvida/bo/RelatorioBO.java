package br.com.petvida.bo;

import br.com.petvida.dao.RelatorioDAO;
import br.com.petvida.dto.FaturamentoMensalDTO;
import br.com.petvida.dto.PagamentoDetalhadoDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import br.com.petvida.dto.FormaPagamentoDTO;
import br.com.petvida.dto.ConsultasVeterinarioDTO;
import br.com.petvida.dto.ConsultasPeriodoDTO;
import java.time.LocalDate;
import br.com.petvida.dto.AnimalMaisAtendidoDTO;
import br.com.petvida.dto.ProcedimentoMaisRealizadoDTO;
import br.com.petvida.dto.AnimaisPorEspecieDTO;

public class RelatorioBO {

    private final RelatorioDAO relatorioDAO;

    public RelatorioBO() {
        this.relatorioDAO = new RelatorioDAO();
    }

    public List<FaturamentoMensalDTO> listarFaturamentoMensal()
            throws SQLException {

        return relatorioDAO.listarFaturamentoMensal();
    }

    // calcular faturamento total
    public BigDecimal calcularFaturamentoTotal(
            List<FaturamentoMensalDTO> relatorios) {

        if (relatorios == null) {
            throw new IllegalArgumentException(
                    "Lista de relatorios nao pode ser nula.");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (FaturamentoMensalDTO relatorio : relatorios) {
            if (relatorio != null && relatorio.getFaturamento() != null) {
                total = total.add(relatorio.getFaturamento());
            }
        }

        return total;
    }

    // listar formas de pagamento
    public List<FormaPagamentoDTO> listarFormasPagamento()
            throws SQLException {

        return relatorioDAO.listarFormasPagamento();
    }

    // relatorio detalhado de pagamentos
    public List<PagamentoDetalhadoDTO> listarPagamentosDetalhados()
            throws SQLException {

        return relatorioDAO.listarPagamentosDetalhados();
    }

    // listar consultas por veterinario
    public List<ConsultasVeterinarioDTO> listarConsultasPorVeterinario()
            throws SQLException {

        return relatorioDAO.listarConsultasPorVeterinario();
    }

    // consultar atendimentos por periodo
    public List<ConsultasPeriodoDTO> listarConsultasPorPeriodo(
            LocalDate dataInicial,
            LocalDate dataFinal) throws SQLException {

        if (dataInicial == null || dataFinal == null) {
            throw new IllegalArgumentException(
                    "As datas devem ser informadas.");
        }

        if (dataFinal.isBefore(dataInicial)) {
            throw new IllegalArgumentException(
                    "A data final nao pode ser anterior a inicial.");
        }

        return relatorioDAO.listarConsultasPorPeriodo(
                dataInicial, dataFinal);
    }

    // animais mais atendidos
    public List<AnimalMaisAtendidoDTO> listarAnimaisMaisAtendidos()
            throws SQLException {

        return relatorioDAO.listarAnimaisMaisAtendidos();
    }

    // procedimentos mais realizados
    public List<ProcedimentoMaisRealizadoDTO> listarProcedimentosMaisRealizados()
            throws SQLException {

        return relatorioDAO.listarProcedimentosMaisRealizados();
    }

    // animais por especie
    public List<AnimaisPorEspecieDTO> listarAnimaisPorEspecie()
            throws SQLException {

        return relatorioDAO.listarAnimaisPorEspecie();
    }
}