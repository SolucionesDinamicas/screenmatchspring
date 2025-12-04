package com.aluracursos.screenmatchspring.principal;

import com.aluracursos.screenmatchspring.modelo.DatosEpisodio;
import com.aluracursos.screenmatchspring.modelo.DatosSerie;
import com.aluracursos.screenmatchspring.modelo.DatosTemporadas;
import com.aluracursos.screenmatchspring.modelo.Episodio;
import com.aluracursos.screenmatchspring.service.ConsumoAPI;
import com.aluracursos.screenmatchspring.service.ConvierteDatos;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=8f3dba8f";
    private ConvierteDatos conversor = new ConvierteDatos();


    public void muestraElMenu(){
        System.out.println("Escribe el nombre de la serie" +
                " que deseas buscar");
        //Busca los datos generales de las series
        var nombreSerie = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE +
        nombreSerie.replace(" ","+") + API_KEY);
        DatosSerie datos = conversor.obtenerDatos(json, DatosSerie.class);

        System.out.println(datos);

        //Busca los datos de todas las temporadas
       // System.out.println("\n ---------------Temporadas------------------");
        List<DatosTemporadas> temporadas = new ArrayList<>();
        for (int i = 1; i <= datos.totalTemporadas(); i++) {
            json = consumoApi.obtenerDatos(URL_BASE + nombreSerie.replace(" ","+")+"&Season="+i+API_KEY);
            var datosTemporadas = conversor.obtenerDatos(json, DatosTemporadas.class);
            temporadas.add((DatosTemporadas) datosTemporadas);
        }
        //temporadas.forEach(System.out::println);

        //Mostrar solo el titulp de los episodios para las temporadas
//        for (int i = 0; i < datos.totalTemporadas(); i++) {
//            List<DatosEpisodio> episodiosTemporada = temporadas.get(i).episodios();
//            for (int j = 0; j < episodiosTemporada.size(); j++) {
//                System.out.println(episodiosTemporada.get(j).titulo());
//            }
//
//        }

        //Hace lo mismo que los dos for anidados pero mas sencillo
        //temporadas.forEach(t ->t.episodios().forEach(e -> System.out.println( e.titulo())));

        //Convertir todas las informaciones a una lista del tipo DatosEpisodio

        List<DatosEpisodio> datosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .collect(Collectors.toList());


        //Top 5 episodios
        //Ordenamos de mayor a menor usando sorted y reversed, limitamos a 5 e imprimimos
        System.out.println("\n---------------------Episodios--------------------");
        datosEpisodios.stream()
                .filter(e -> !e.evaluacion().equalsIgnoreCase("N/A"))
//                .peek(e -> System.out.println("Primer filtro N/A " + e))
                .sorted(Comparator.comparing(DatosEpisodio::evaluacion).reversed())
//                .peek(e -> System.out.println("Segundo filtro ordenacion mayor a menor " + e))
                .map(e -> e.titulo().toUpperCase())
//                .peek(e -> System.out.println("tercero mayusculas  " + e))
                .limit(5);
//                .forEach(System.out::println);
        //Convirtiendo los datos a una lista del tipo episodio
        List<Episodio> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                        .map(d -> new Episodio(t.numero(),d)))
                .collect(Collectors.toList());
//        episodios.forEach(System.out::println);

        //Busqueda de episodios a partir de x años
//        System.out.println("Indica el año a partir del cual deseas ver los episodios");
//        var fecha = teclado.nextInt();
//        teclado.nextLine();

//        LocalDate fechaBusqueda = LocalDate.of(fecha, 1, 1);

        //Formato para recibir la fecha por dia mes y año
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        episodios.stream()
//                .filter(e -> e.getFechaDeLanzamiento() != null && e.getFechaDeLanzamiento().isAfter(fechaBusqueda))
//                .forEach(e -> System.out.println(
//                        " [" + "Temporada " + e.getTemporada() +
//                                " Episodio " + e.getTitulo() +
//                                " Fecha de lanzamiento " + e.getFechaDeLanzamiento().format(dtf) + "]" //Pasamos el formato dtf
//                ));

        //Busca episodios por pedazo del titulo
//        System.out.println("Por favor escriba el titulo del episodio a ver");
//        var pedazoTitulo = teclado.nextLine();
//        Optional<Episodio> episodioBuscado = episodios.stream()
//                .filter(e -> e.getTitulo().toUpperCase().contains(pedazoTitulo.toUpperCase()))
//                .findFirst();
//        if (episodioBuscado.isPresent()){
//            System.out.println("--Episodio encontrado---\n");
//            System.out.println("Los datos son: \n" +episodioBuscado.get());
//        } else {
//            System.out.println("Episodio no encontrado");
//        }

// Muestra las evaluaciones por temporada eliminando las que no han sido evaluadas por el usuario
        System.out.println("\n---Evaluaciones---");
        Map<Integer, Double> evaluacionesPorTemporada = episodios.stream()
                .filter(e -> e.getEvaluacion() > 0.0)
                .collect(Collectors.groupingBy(Episodio::getTemporada,
                        Collectors.averagingDouble(Episodio::getEvaluacion)));
        System.out.println("Evaluaciones por temporada: ");
        System.out.println(evaluacionesPorTemporada);

//Calcular estadisticas con DoubleSummaryStatistics
        System.out.println("\n---Estadisticas--");
        DoubleSummaryStatistics est = episodios.stream()
                .filter(e -> e.getEvaluacion() > 0.0)
                .collect(Collectors.summarizingDouble(Episodio::getEvaluacion));
        System.out.println("Media de las evaluaciones " + est.getAverage());
        System.out.println("Episodio mejor evaluado: " + est.getMax());
        System.out.println("Episodio peor evaluado " + est.getMin());



    }
}
