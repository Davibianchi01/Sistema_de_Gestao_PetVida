package br.com.petvida.dto;

public class RacaDTO {

    private int codigo;
    private String nome;
    private int codigoEspecie;

    public RacaDTO() {}

    public RacaDTO(int codigo, String nome, int codigoEspecie) {
        this.codigo = codigo;
        this.nome = nome;
        this.codigoEspecie = codigoEspecie;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCodigoEspecie() { return codigoEspecie; }
    public void setCodigoEspecie(int codigoEspecie) { this.codigoEspecie = codigoEspecie; }

    @Override
    public String toString() { return nome; }
}
