package br.com.petvida.model;

public class Raca {

    private int codigo;
    private String nome;
    private Especie especie;

    // contrutores
    public Raca() {
    }

    public Raca(int codigo, String nome,
                Especie especie) {

        this.codigo = codigo;
        this.nome = nome;
        setEspecie(especie);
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

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {

        if (especie == null) {
            throw new IllegalArgumentException(
                    "A raça precisa pertencer a uma espécie.");
        }

        this.especie = especie;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Raca [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);

        if (especie != null) {
            builder.append(", especie=")
                    .append(especie.getNome());
        }

        builder.append("]");

        return builder.toString();
    }
}