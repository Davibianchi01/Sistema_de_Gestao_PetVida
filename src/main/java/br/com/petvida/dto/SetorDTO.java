package br.com.petvida.dto;

public class SetorDTO {

    private int codigo;
    private String nome;

    public SetorDTO() {
    }

    public SetorDTO(String nome) {
        this.nome = nome;
    }

    public SetorDTO(int codigo, String nome) {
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

    public boolean possuiNome() {
        return nome != null && !nome.isBlank();
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Setor [");
        builder.append("codigo=").append(codigo);
        builder.append(", nome=").append(nome);
        builder.append("]");

        return builder.toString();
    }
}