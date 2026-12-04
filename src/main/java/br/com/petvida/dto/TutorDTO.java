package br.com.petvida.dto;

import java.time.LocalDate;

public class TutorDTO {

    private String cpf;
    private String nome;
    private String telefone;
    private String endereco;
    private LocalDate dataCadastro;

    public TutorDTO() {
    }

    public TutorDTO(String cpf, String nome,
                    String telefone, String endereco) {
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public TutorDTO(String cpf, String nome, String telefone,
                    String endereco, LocalDate dataCadastro) {
        this(cpf, nome, telefone, endereco);
        this.dataCadastro = dataCadastro;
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

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Tutor [");
        builder.append("cpf=").append(cpf);
        builder.append(", nome=").append(nome);
        builder.append(", telefone=").append(telefone);
        builder.append(", endereco=").append(endereco);
        builder.append(", dataCadastro=").append(dataCadastro);
        builder.append("]");

        return builder.toString();
    }
}