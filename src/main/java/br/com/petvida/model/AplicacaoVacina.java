package br.com.petvida.model;

import java.time.LocalDate;

public class AplicacaoVacina {

    // atributos
    private final Animal animal;
    private Vacina vacina;
    private LocalDate dataAplicacao;

    // construtor completo
    public AplicacaoVacina(Animal animal, Vacina vacina,
                           LocalDate dataAplicacao) {

        if (animal == null) {
            throw new IllegalArgumentException(
                    "Animal nao pode ser nulo.");
        }

        setVacina(vacina);
        setDataAplicacao(dataAplicacao);

        this.animal = animal;

        animal.registrarAplicacaoVacina(this);
    }

    // getters e setters

    public Animal getAnimal() {
        return animal;
    }

    public Vacina getVacina() {
        return vacina;
    }

    public void setVacina(Vacina vacina) {

        if (vacina == null) {
            throw new IllegalArgumentException(
                    "Vacina nao pode ser nula.");
        }

        this.vacina = vacina;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(LocalDate dataAplicacao) {

        if (dataAplicacao == null ||
                dataAplicacao.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Data da aplicacao invalida.");
        }

        this.dataAplicacao = dataAplicacao;
    }

    public String identificarAplicacao() {

        return "Vacina " + vacina.getNome()
                + " aplicada em " + animal.getNome()
                + " no dia " + dataAplicacao;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("AplicacaoVacina [");
        builder.append("animal=").append(animal.getNome());
        builder.append(", vacina=").append(vacina.getNome());
        builder.append(", dataAplicacao=").append(dataAplicacao);
        builder.append("]");

        return builder.toString();
    }
}