package br.com.petvida.model;

import java.math.BigDecimal;

public class Funcionario extends Pessoa {

    // atributos
    private int codigo;
    private BigDecimal salario;
    private Setor setor;
    private Cargo cargoObjeto;
    private String cargo;

    // construtores
    public Funcionario() {
        super();
    }

    public Funcionario(String cpf, String nome, String cargo) {
        super(cpf, nome);
        setCargo(cargo);
    }

    public Funcionario(int codigo, String cpf, String nome,
                       String cargo, BigDecimal salario) {

        super(cpf, nome);

        this.codigo = codigo;
        this.salario = salario;
        setCargo(cargo);
    }

    // getters e Setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {

        this.cargo = cargo;

        // evita manter um objeto Cargo incompatível
        if (cargoObjeto != null &&
                (cargo == null ||
                        cargoObjeto.getNome() == null ||
                        !cargoObjeto.getNome()
                                .equalsIgnoreCase(cargo.trim()))) {

            cargoObjeto = null;
        }
    }

    public Cargo getCargoObjeto() {
        return cargoObjeto;
    }

    public void setCargoObjeto(Cargo novoCargo) {

        if (novoCargo == null) {
            throw new IllegalArgumentException(
                    "O cargo do funcionário é obrigatório.");
        }

        if (novoCargo.getNome() == null ||
                novoCargo.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O cargo precisa possuir um nome.");
        }

        this.cargoObjeto = novoCargo;
        this.cargo = novoCargo.getNome();
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor novoSetor) {

        if (this.setor == novoSetor) {
            return;
        }

        // Remover do setor anterior
        if (this.setor != null) {
            this.setor.desvincularFuncionario(this);
        }

        this.setor = novoSetor;

        if (novoSetor != null) {
            novoSetor.registrarFuncionario(this);
        }
    }

    public boolean ehVeterinario() {

        String nomeCargo = getCargo();

        if (nomeCargo == null) {
            return false;
        }

        return nomeCargo.equalsIgnoreCase("Veterinário")
                || nomeCargo.equalsIgnoreCase("Veterinária")
                || nomeCargo.equalsIgnoreCase("Veterinario")
                || nomeCargo.equalsIgnoreCase("Veterinaria");
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Funcionario [");
        builder.append("codigo=").append(codigo);
        builder.append(", cpf=").append(getCpf());
        builder.append(", nome=").append(getNome());
        builder.append(", cargo=").append(getCargo());
        builder.append(", salario=").append(salario);
        builder.append(", veterinario=").append(ehVeterinario());

        if (cargoObjeto != null) {
            builder.append(", codigoCargo=")
                    .append(cargoObjeto.getCodigo());
        }

        if (setor != null) {
            builder.append(", setor=")
                    .append(setor.getNome());
        } else {
            builder.append(", setor=Não definido");
        }

        builder.append("]");

        return builder.toString();
    }
}