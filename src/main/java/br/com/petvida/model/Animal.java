package br.com.petvida.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Animal {

    // atributos
    private int codigo;
    private String nome;
    private String sexo;
    private LocalDate dataNascimento;
    private BigDecimal peso;
    private Tutor tutor;

    // novos relacionamentos
    private Especie especieObjeto;
    private Raca racaObjeto;

    private String especie;
    private String raca;

    // historico das vacinas
    private final List<AplicacaoVacina> aplicacoesVacina =
            new ArrayList<>();

    public Animal() {
    }

    // construtor completo
    public Animal(int codigo, String nome,
                  String especie, String raca,
                  String sexo, LocalDate dataNascimento,
                  BigDecimal peso, Tutor tutor) {

        this.codigo = codigo;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;

        atualizarPeso(peso);
        setTutor(tutor);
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
        atualizarPeso(peso);
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {

        if (especieObjeto != null &&
                (especie == null ||
                        especieObjeto.getNome() == null ||
                        !especieObjeto.getNome()
                                .equalsIgnoreCase(especie.trim()))) {

            especieObjeto = null;
            racaObjeto = null;
        }

        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {

        if (racaObjeto != null &&
                (raca == null ||
                        racaObjeto.getNome() == null ||
                        !racaObjeto.getNome()
                                .equalsIgnoreCase(raca.trim()))) {

            racaObjeto = null;
        }

        this.raca = raca;
    }

    public Especie getEspecieObjeto() {
        return especieObjeto;
    }

    public void setEspecieObjeto(Especie novaEspecie) {

        if (novaEspecie == null) {
            throw new IllegalArgumentException(
                    "A espécie do animal é obrigatória.");
        }

        if (racaObjeto != null &&
                racaObjeto.getEspecie().getCodigo()
                        != novaEspecie.getCodigo()) {

            racaObjeto = null;
            raca = null;
        }

        this.especieObjeto = novaEspecie;
        this.especie = novaEspecie.getNome();
    }

    public Raca getRacaObjeto() {
        return racaObjeto;
    }

    public void setRacaObjeto(Raca novaRaca) {

        if (novaRaca == null ||
                novaRaca.getEspecie() == null) {

            throw new IllegalArgumentException(
                    "A raça precisa pertencer a uma espécie.");
        }

        Especie especieDaRaca = novaRaca.getEspecie();

        if (especieObjeto != null &&
                especieObjeto.getCodigo()
                        != especieDaRaca.getCodigo()) {

            throw new IllegalArgumentException(
                    "A raça não pertence à espécie do animal.");
        }

        if (especieObjeto == null &&
                especie != null &&
                !especie.equalsIgnoreCase(
                        especieDaRaca.getNome())) {

            throw new IllegalArgumentException(
                    "A raça não corresponde à espécie informada.");
        }

        if (especieObjeto == null) {
            setEspecieObjeto(especieDaRaca);
        }

        this.racaObjeto = novaRaca;
        this.raca = novaRaca.getNome();
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor novoTutor) {

        if (this.tutor == novoTutor) {
            return;
        }

        if (this.tutor != null) {
            this.tutor.desvincularAnimal(this);
        }

        this.tutor = novoTutor;

        if (novoTutor != null) {
            novoTutor.registrarAnimal(this);
        }
    }


    public void atualizarPeso(BigDecimal novoPeso) {

        if (novoPeso == null ||
                novoPeso.compareTo(BigDecimal.ZERO) <= 0 ||
                novoPeso.compareTo(
                        new BigDecimal("999.99")) > 0 ||
                novoPeso.scale() > 2) {

            throw new IllegalArgumentException(
                    "Peso do animal inválido.");
        }

        this.peso = novoPeso;
    }

    public AplicacaoVacina aplicarVacina(
            Vacina vacina, LocalDate dataAplicacao) {

        return new AplicacaoVacina(
                this, vacina, dataAplicacao);
    }

    void registrarAplicacaoVacina(
            AplicacaoVacina aplicacao) {

        if (aplicacao == null ||
                aplicacao.getAnimal() != this) {

            throw new IllegalArgumentException(
                    "Aplicação não pertence a este animal.");
        }

        if (!aplicacoesVacina.contains(aplicacao)) {
            aplicacoesVacina.add(aplicacao);
        }
    }

    public List<AplicacaoVacina> listarAplicacoesVacina() {

        return List.copyOf(aplicacoesVacina);
    }

    public int quantidadeVacinasAplicadas() {

        return aplicacoesVacina.size();
    }

    public boolean possuiTutor() {

        return tutor != null;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Animal [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append(", especie=").append(especie);
        builder.append(", raca=").append(raca);
        builder.append(", sexo=").append(sexo);
        builder.append(", dataNascimento=")
                .append(dataNascimento);
        builder.append(", peso=").append(peso);

        if (especieObjeto != null) {
            builder.append(", codigoEspecie=")
                    .append(especieObjeto.getCodigo());
        }

        if (racaObjeto != null) {
            builder.append(", codigoRaca=")
                    .append(racaObjeto.getCodigo());
        }

        if (tutor != null) {
            builder.append(", tutor=")
                    .append(tutor.getNome());
        } else {
            builder.append(", tutor=Não definido");
        }

        builder.append(", vacinasAplicadas=")
                .append(aplicacoesVacina.size());

        builder.append("]");

        return builder.toString();
    }
}