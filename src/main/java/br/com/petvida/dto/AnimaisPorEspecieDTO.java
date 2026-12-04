package br.com.petvida.dto;

public class AnimaisPorEspecieDTO {

    private String especie;
    private int quantidade;

    public AnimaisPorEspecieDTO() {
    }

    public AnimaisPorEspecieDTO(String especie, int quantidade) {
        this.especie = especie;
        this.quantidade = quantidade;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("AnimaisPorEspecie [");
        builder.append("especie=").append(especie);
        builder.append(", quantidade=").append(quantidade);
        builder.append("]");

        return builder.toString();
    }
}