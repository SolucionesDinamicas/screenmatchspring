package com.aluracursos.screenmatchspring.service;

import com.aluracursos.screenmatchspring.modelo.DatosSerie;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvierteDatos implements IConvierteDatos {

    //herramienta que permite leer y mapear los valores JSON.
    private ObjectMapper objectMapper = new ObjectMapper();

    //Sobreescribimos el metodo para que sea genérico y reciba diferentes objetos
    @Override
    public <T> T obtenerDatos(String json, Class clase) {
        try {
            return (T) objectMapper.readValue (json,clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
