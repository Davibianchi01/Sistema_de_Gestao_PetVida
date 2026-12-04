package br.com.petvida.model;

public class Pessoa {

    private String cpf;
    private String nome;
    private String telefone;
    private String endereco;

    public Pessoa() {
    }

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public Pessoa(String cpf, String nome,
                  String telefone, String endereco) {

        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }


    public boolean possuiCpf() {
        return cpf != null && !cpf.isBlank();
    }

    public boolean possuiNome() {
        return nome != null && !nome.isBlank();
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();
        builder.append("Pessoa [");
        builder.append("cpf=").append(cpf);
        builder.append(", nome=").append(nome);
        builder.append(", telefone=").append(telefone);
        builder.append(", endereco=").append(endereco);
        builder.append("]");
        return builder.toString();
    }
}