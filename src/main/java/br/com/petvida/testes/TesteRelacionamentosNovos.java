package br.com.petvida.testes;

import br.com.petvida.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TesteRelacionamentosNovos {

    public static void main(String[] args) {

        Cargo cargo = new Cargo(
                1,
                "Veterinário",
                "Atendimento clínico"
        );

        Funcionario funcionario = new Funcionario(
                100,
                "123.456.789-00",
                "João",
                "Veterinário",
                new BigDecimal("4500.00")
        );

        funcionario.setCargoObjeto(cargo);

        System.out.println("=== FUNCIONARIO ===");
        System.out.println(funcionario);

        System.out.println(
                "Cargo associado: "
                        + funcionario.getCargoObjeto().getNome()
        );

        System.out.println(
                "É veterinário? "
                        + funcionario.ehVeterinario()
        );

        Especie especie = new Especie(
                1, "Cachorro"
        );

        Raca raca = new Raca(
                1, "Labrador", especie
        );

        Animal animal = new Animal(
                999,
                "Thor",
                "Cachorro",
                "Labrador",
                "M",
                LocalDate.of(2022, 5, 10),
                new BigDecimal("25.50"),
                null
        );

        animal.setEspecieObjeto(especie);
        animal.setRacaObjeto(raca);

        System.out.println("\n=== ANIMAL ===");
        System.out.println(animal);

        System.out.println(
                "Espécie associada: "
                        + animal.getEspecieObjeto().getNome()
        );

        System.out.println(
                "Raça associada: "
                        + animal.getRacaObjeto().getNome()
        );

        System.out.println(
                "\nTeste concluído com sucesso!"
        );
    }
}