package br.com.alura.demo.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEpisodios(@JsonAlias("Title") String titullo,
                            @JsonAlias("Episode") Integer numero,
                            @JsonAlias("imdbRating") String avalicao,
                            @JsonAlias("Released") String dataLancamento) {

}
