package br.com.petvida.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AnimalDTO {

    private int codigo;
    private String nome;
    private String especie;
    private String raca;
    private String sexo;
    private LocalDate dataNascimento;
    private BigDecimal peso;
    private String cpfTutor;
    private Integer codigoEspecie;
    private Integer codigoRaca;

    public AnimalDTO() {
    }

    public AnimalDTO(int codigo, String nome,
                     String especie, String raca,
                     String sexo, LocalDate dataNascimento,
                     BigDecimal peso, String cpfTutor) {

        this.codigo = codigo;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.peso = peso;
        this.cpfTutor = cpfTutor;
    }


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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public String getCpfTutor() {
        return cpfTutor;
    }

    public void setCpfTutor(String cpfTutor) {
        this.cpfTutor = cpfTutor;
    }

    public Integer getCodigoEspecie() {
        return codigoEspecie;
    }

    public void setCodigoEspecie(Integer codigoEspecie) {
        this.codigoEspecie = codigoEspecie;
    }

    public Integer getCodigoRaca() {
        return codigoRaca;
    }

    public void setCodigoRaca(Integer codigoRaca) {
        this.codigoRaca = codigoRaca;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome +
                " | " + especie +
                " | " + raca;
    }
}