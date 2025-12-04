package com.aluracursos.screenmatchspring.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.core.style.ToStringCreator;

@JsonIgnoreProperties(ignoreUnknown = true)

public record DatosSerie(

           @JsonAlias("Title") String titulo,
           @JsonAlias("totalSeasons") Integer totalTemporadas,
           @JsonAlias("imdbRating") String evaluacion) {

}
