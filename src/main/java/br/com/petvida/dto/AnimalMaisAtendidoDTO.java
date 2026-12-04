package br.com.petvida.dto;

public class AnimalMaisAtendidoDTO {

    private int codigoAnimal;
    private String nomeAnimal;
    private String especie;
    private int totalConsultas;

    public AnimalMaisAtendidoDTO() {
    }

    public AnimalMaisAtendidoDTO(int codigoAnimal,
                                 String nomeAnimal,
                                 String especie,
                                 int totalConsultas) {

        this.codigoAnimal = codigoAnimal;
        this.nomeAnimal = nomeAnimal;
        this.especie = especie;
        this.totalConsultas = totalConsultas;
    }

    public int getCodigoAnimal() {
        return codigoAnimal;
    }

    public void setCodigoAnimal(int codigoAnimal) {
        this.codigoAnimal = codigoAnimal;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public void setNomeAnimal(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getTotalConsultas() {
        return totalConsultas;
    }

    public void setTotalConsultas(int totalConsultas) {
        this.totalConsultas = totalConsultas;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("AnimalMaisAtendido [");
        builder.append("codigo=").append(codigoAnimal);
        builder.append(", animal=").append(nomeAnimal);
        builder.append(", especie=").append(especie);
        builder.append(", totalConsultas=").append(totalConsultas);
        builder.append("]");

        return builder.toString();
    }
}