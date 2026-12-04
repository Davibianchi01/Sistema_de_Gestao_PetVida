package br.com.petvida.testes;

import br.com.petvida.controller.EspecieController;
import br.com.petvida.controller.RacaController;
import br.com.petvida.dto.EspecieDTO;
import br.com.petvida.dto.RacaDTO;
import java.sql.SQLException;
import java.util.List;

public class TesteEspecieRacaMVC {

    public static void main(String[] args) {
        EspecieController especiesController = new EspecieController();
        RacaController racasController = new RacaController();
        try {
            List<EspecieDTO> especies = especiesController.listarEspecies();
            if (especies.isEmpty()) {
                throw new IllegalStateException("Nenhuma espécie cadastrada.");
            }

            int totalRacas = 0;
            System.out.println("=== ESPÉCIES E RAÇAS NO MYSQL ===");
            System.out.println("Total de espécies: " + especies.size());

            for (EspecieDTO especie : especies) {
                List<RacaDTO> racas = racasController
                        .listarRacasPorEspecie(especie.getCodigo());
                System.out.println("\nEspécie: " + especie.getNome()
                        + " (código " + especie.getCodigo() + ")");

                for (RacaDTO raca : racas) {
                    if (raca.getCodigoEspecie() != especie.getCodigo()) {
                        throw new IllegalStateException(
                                "Raça vinculada à espécie errada: " + raca.getNome());
                    }
                    RacaDTO encontrada = racasController.buscarPorCodigo(raca.getCodigo());
                    if (encontrada == null || encontrada.getCodigoEspecie() != especie.getCodigo()) {
                        throw new IllegalStateException("Erro ao consultar raça: " + raca.getCodigo());
                    }
                    System.out.println("  - " + raca.getNome()
                            + " (código " + raca.getCodigo() + ")");
                }
                totalRacas += racas.size();
            }

            System.out.println("\nTotal de raças: " + totalRacas);
            if (totalRacas == 0) {
                throw new IllegalStateException("Nenhuma raça encontrada.");
            }
            System.out.println("Teste Espécie/Raça MVC concluído com sucesso!");
        } catch (SQLException e) {
            throw new IllegalStateException("Falha ao consultar o banco petvida.", e);
        }
    }
}