package br.com.petvida.dto;

public class ConsultasVeterinarioDTO {

    private int codigoVeterinario;
    private String nomeVeterinario;
    private int totalConsultas;

    public ConsultasVeterinarioDTO() {
    }

    public ConsultasVeterinarioDTO(
            int codigoVeterinario,
            String nomeVeterinario,
            int totalConsultas) {

        this.codigoVeterinario = codigoVeterinario;
        this.nomeVeterinario = nomeVeterinario;
        this.totalConsultas = totalConsultas;
    }

    public int getCodigoVeterinario() {
        return codigoVeterinario;
    }

    public void setCodigoVeterinario(int codigoVeterinario) {
        this.codigoVeterinario = codigoVeterinario;
    }

    public String getNomeVeterinario() {
        return nomeVeterinario;
    }

    public void setNomeVeterinario(String nomeVeterinario) {
        this.nomeVeterinario = nomeVeterinario;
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

        builder.append("ConsultasVeterinario [");
        builder.append("codigo=").append(codigoVeterinario);
        builder.append(", veterinario=").append(nomeVeterinario);
        builder.append(", totalConsultas=").append(totalConsultas);
        builder.append("]");

        return builder.toString();
    }
}