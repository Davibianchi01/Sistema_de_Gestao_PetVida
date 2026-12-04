package br.com.petvida.testes;

import br.com.petvida.bo.AnimalBO;
import br.com.petvida.bo.HistoricoAnimalBO;
import br.com.petvida.dto.AnimalDTO;
import br.com.petvida.dto.HistoricoConsultaDTO;
import br.com.petvida.dto.HistoricoVacinaDTO;
import br.com.petvida.dto.HistoricoProcedimentoDTO;

import java.sql.SQLException;
import java.util.List;

public class TesteHistoricoAnimal {

    public static void main(String[] args) {

        AnimalBO animalBO = new AnimalBO();
        HistoricoAnimalBO historicoBO = new HistoricoAnimalBO();

        int codigoAnimal = 1;

        try {

            AnimalDTO animal =
                    animalBO.buscarPorCodigo(codigoAnimal);

            if (animal == null) {
                System.out.println("Animal nao encontrado.");
                return;
            }

            System.out.println(
                    "=== HISTORICO COMPLETO DO ANIMAL ===");

            System.out.println("Codigo: " + animal.getCodigo());
            System.out.println("Nome: " + animal.getNome());
            System.out.println("Especie: " + animal.getEspecie());
            System.out.println("Raca: " + animal.getRaca());
            System.out.println("Tutor (CPF): " +
                    animal.getCpfTutor());

            List<HistoricoConsultaDTO> consultas =
                    historicoBO.listarConsultas(codigoAnimal);

            System.out.println("\n=== CONSULTAS ===");

            if (consultas.isEmpty()) {
                System.out.println("Nenhuma consulta encontrada.");
            }

            for (HistoricoConsultaDTO consulta : consultas) {
                System.out.println(consulta);
            }

            List<HistoricoVacinaDTO> vacinas =
                    historicoBO.listarVacinas(codigoAnimal);

            System.out.println("\n=== VACINAS ===");

            if (vacinas.isEmpty()) {
                System.out.println("Nenhuma vacina encontrada.");
            }

            for (HistoricoVacinaDTO vacina : vacinas) {
                System.out.println(vacina);
            }

            List<HistoricoProcedimentoDTO> procedimentos =
                    historicoBO.listarProcedimentos(codigoAnimal);

            System.out.println("\n=== PROCEDIMENTOS ===");

            if (procedimentos.isEmpty()) {
                System.out.println("Nenhum procedimento encontrado.");
            }

            for (HistoricoProcedimentoDTO procedimento : procedimentos) {
                System.out.println(procedimento);
            }

            System.out.println("\n=== RESUMO ===");

            System.out.println(
                    "Total de consultas: " + consultas.size());

            System.out.println(
                    "Total de vacinas: " + vacinas.size());

            System.out.println(
                    "Total de registros de procedimentos: "
                            + procedimentos.size());

            System.out.println("\nTeste concluido!");

        } catch (SQLException | IllegalArgumentException
                 | IllegalStateException e) {

            System.out.println(
                    "Erro ao consultar historico: " + e.getMessage());
        }
    }
}