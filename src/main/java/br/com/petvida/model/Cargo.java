package br.com.petvida.model;

public class Cargo {

    private int codigo;
    private String nome;
    private String descricao;

    public Cargo() {
    }

    public Cargo(int codigo, String nome,
                 String descricao) {

        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();
        builder.append("Cargo [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append(", descricao=").append(descricao);
        builder.append("]");
        return builder.toString();
    }
}