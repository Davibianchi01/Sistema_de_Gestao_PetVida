package br.com.petvida.dto;

import java.math.BigDecimal;

public class FuncionarioDTO {

    private int codigo;
    private String nome;
    private String cpf;
    private String telefone;
    private String cargo; // Compatibilidade temporaria com o MVC atual
    private BigDecimal salario;
    private int codigoSetor;

    private Integer codigoCargo;
    private String endereco;

    public FuncionarioDTO() {
    }

    // construtor original, preservado para os Controllers e BOs existentes
    public FuncionarioDTO(int codigo, String nome, String cpf,
                          String telefone, String cargo,
                          BigDecimal salario, int codigoSetor) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.cargo = cargo;
        this.salario = salario;
        this.codigoSetor = codigoSetor;
    }

    public FuncionarioDTO(int codigo, String nome, String cpf,
                          String telefone, String cargo,
                          BigDecimal salario, int codigoSetor,
                          Integer codigoCargo, String endereco) {
        this(codigo, nome, cpf, telefone, cargo, salario, codigoSetor);
        this.codigoCargo = codigoCargo;
        this.endereco = endereco;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public int getCodigoSetor() {
        return codigoSetor;
    }

    public void setCodigoSetor(int codigoSetor) {
        this.codigoSetor = codigoSetor;
    }

    public Integer getCodigoCargo() {
        return codigoCargo;
    }

    public void setCodigoCargo(Integer codigoCargo) {
        this.codigoCargo = codigoCargo;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public boolean ehVeterinario() {
        if (cargo == null) {
            return false;
        }
        String nomeCargo = cargo.trim();
        return nomeCargo.equalsIgnoreCase("Veterinário")
                || nomeCargo.equalsIgnoreCase("Veterinária")
                || nomeCargo.equalsIgnoreCase("Veterinario")
                || nomeCargo.equalsIgnoreCase("Veterinaria");
    }

    @Override
    public String toString() {
        return "Funcionario [codigo=" + codigo
                + ", nome=" + nome
                + ", cpf=" + cpf
                + ", telefone=" + telefone
                + ", endereco=" + endereco
                + ", cargo=" + cargo
                + ", codigoCargo=" + codigoCargo
                + ", salario=" + salario
                + ", codigoSetor=" + codigoSetor + "]";
    }
}