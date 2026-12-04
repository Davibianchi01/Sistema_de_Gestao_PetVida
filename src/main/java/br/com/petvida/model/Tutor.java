package br.com.petvida.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tutor extends Pessoa {

    private LocalDate dataCadastro;

    private final List<Animal> animais = new ArrayList<>();

    public Tutor() {
        super();
    }

    public Tutor(String cpf, String nome,
                 String telefone, String endereco) {

        super(cpf, nome, telefone, endereco);
    }

    public Tutor(String cpf, String nome,
                 String telefone, String endereco,
                 LocalDate dataCadastro) {

        super(cpf, nome, telefone, endereco);
        setDataCadastro(dataCadastro);
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {

        if (dataCadastro != null &&
                dataCadastro.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "A data de cadastro nao pode ser futura.");
        }

        this.dataCadastro = dataCadastro;
    }

    public void adicionarAnimal(Animal animal) {

        if (animal == null) {
            throw new IllegalArgumentException(
                    "Animal nao pode ser nulo.");
        }

        animal.setTutor(this);
    }

    void registrarAnimal(Animal animal) {

        if (!animais.contains(animal)) {
            animais.add(animal);
        }
    }

    void desvincularAnimal(Animal animal) {

        animais.remove(animal);
    }

    public List<Animal> listarAnimais() {

        return List.copyOf(animais);
    }

    public int quantidadeAnimais() {

        return animais.size();
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();
        builder.append("Tutor [");
        builder.append("cpf=").append(getCpf());
        builder.append(", nome=").append(getNome());
        builder.append(", telefone=").append(getTelefone());
        builder.append(", endereco=").append(getEndereco());
        builder.append(", dataCadastro=").append(dataCadastro);
        builder.append(", quantidadeAnimais=").append(animais.size());
        builder.append("]");
        return builder.toString();
    }
}