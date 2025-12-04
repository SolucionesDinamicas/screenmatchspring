package com.aluracursos.screenmatchspring;

import com.aluracursos.screenmatchspring.modelo.DatosEpisodio;
import com.aluracursos.screenmatchspring.modelo.DatosSerie;
import com.aluracursos.screenmatchspring.modelo.DatosTemporadas;
import com.aluracursos.screenmatchspring.principal.EjemploStreams;
import com.aluracursos.screenmatchspring.principal.Principal;
import com.aluracursos.screenmatchspring.service.ConsumoAPI;
import com.aluracursos.screenmatchspring.service.ConvierteDatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchspringApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchspringApplication.class, args);
	}

    //Este metodo sobreescrito de la implementación de CommandLineRunner carga información
    //Solo despúes de iniciar la aplciación
    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal();
        principal.muestraElMenu();

        //Usamos este ejemplo para mostrar que se puede hacer con stream en cadenas
//        EjemploStreams ejemploStreams = new EjemploStreams();
//        ejemploStreams.muestraEjemplo();

    }
}
