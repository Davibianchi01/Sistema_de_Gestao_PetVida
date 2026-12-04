package br.com.petvida.dto;

import java.time.LocalDate;

// a chave primaria da tabela animal_vacina tem tres partes

public class AplicacaoVacinaDTO {
    private int codigoAnimal;
    private int codigoVacina;
    private LocalDate dataAplicacao;

    public AplicacaoVacinaDTO() { }

    public AplicacaoVacinaDTO(int codigoAnimal, int codigoVacina, LocalDate dataAplicacao) {
        this.codigoAnimal = codigoAnimal;
        this.codigoVacina = codigoVacina;
        this.dataAplicacao = dataAplicacao;
    }

    public int getCodigoAnimal() { return codigoAnimal; }
    public void setCodigoAnimal(int codigoAnimal) { this.codigoAnimal = codigoAnimal; }
    public int getCodigoVacina() { return codigoVacina; }
    public void setCodigoVacina(int codigoVacina) { this.codigoVacina = codigoVacina; }
    public LocalDate getDataAplicacao() { return dataAplicacao; }
    public void setDataAplicacao(LocalDate dataAplicacao) { this.dataAplicacao = dataAplicacao; }

    @Override
    public String toString() {
        return "Aplicacao [animal=" + codigoAnimal + ", vacina=" + codigoVacina +
               ", data=" + dataAplicacao + "]";
    }
}