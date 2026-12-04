package br.com.petvida.model;

import java.util.ArrayList;
import java.util.List;

public class Setor {

    private int codigo;
    private String nome;
    private final List<Funcionario> funcionarios = new ArrayList<>();

    // construtores
    public Setor() {
    }

    public Setor(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    // getters e setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // adicionar funcionario ao setor
    public void adicionarFuncionario(Funcionario funcionario) {

        if (funcionario == null) {
            throw new IllegalArgumentException(
                    "Funcionario nao pode ser nulo.");
        }

        funcionario.setSetor(this);
    }

    // metodos internos de associacao
    void registrarFuncionario(Funcionario funcionario) {
        if (!funcionarios.contains(funcionario)) {
            funcionarios.add(funcionario);
        }
    }

    void desvincularFuncionario(Funcionario funcionario) {
        funcionarios.remove(funcionario);
    }

    // listar funcionarios do setor
    public List<Funcionario> listarFuncionarios() {
        return List.copyOf(funcionarios);
    }

    public int quantidadeFuncionarios() {
        return funcionarios.size();
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Setor [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append(", quantidadeFuncionarios=")
                .append(funcionarios.size());
        builder.append("]");

        return builder.toString();
    }
}