package br.com.alura.demo.model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Episodios {
    private Integer temporada;
    private String titulo;
    private Integer numeroEpisodio;
    private Double avalicao;
    private LocalDate dataLancamento;

    public Episodios(Integer numeroTemporada, DadosEpisodios dadosEpisodios) {
        this.temporada =numeroTemporada;
        this.titulo = dadosEpisodios.titullo();
        this.numeroEpisodio = dadosEpisodios.numero();
       try{
           this.avalicao = Double.valueOf(dadosEpisodios.avalicao());
       }catch (NumberFormatException ex) {
           this.avalicao = 0.0;
       }
        try{
            this.dataLancamento = LocalDate.parse(dadosEpisodios.dataLancamento());
        }catch (DateTimeParseException ex){
            this.dataLancamento = null;
        }
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public Double getAvalicao() {
        return avalicao;
    }

    public void setAvalicao(Double avalicao) {
        this.avalicao = avalicao;
    }

    public Integer getNumero() {
        return numeroEpisodio;
    }

    public void setNumero(Integer numero) {
        this.numeroEpisodio = numero;
    }

    public String getTitullo() {
        return titulo;
    }

    public void setTitullo(String titullo) {
        this.titulo = titullo;
    }

    public Integer getTemporada() {
        return temporada;
    }

    public void setTemporada(Integer temporada) {
        this.temporada = temporada;
    }

    @Override
    public String toString() {
        return "temporada=" + temporada +
                ", titulo='" + titulo + '\'' +
                ", numeroEpisodio=" + numeroEpisodio +
                ", avalicao=" + avalicao +
                ", dataLancamento=" + dataLancamento ;
    }
}
