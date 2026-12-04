package br.com.petvida.model;

public class Especie {

    private int codigo;
    private String nome;

    public Especie() {
    }

    public Especie(int codigo, String nome) {

        this.codigo = codigo;
        this.nome = nome;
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

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Especie [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append("]");

        return builder.toString();
    }
}