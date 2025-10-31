import entidades.Libro;
import java.util.*;

import static java.util.stream.Collectors.*;

public class Caso3Libros {
    public static void main(String[] args) {
        List<Libro> libros = List.of(
                new Libro("El Quijote", "Cervantes", 500, 1200.0),
                new Libro("Cien Años de Soledad", "García Márquez", 400, 950.0),
                new Libro("Ficciones", "Borges", 250, 800.0),
                new Libro("Rayuela", "Cortázar", 600, 1100.0),
                new Libro("El Aleph", "Borges", 320, 850.0)
        );

        //Títulos con más de 300 páginas
        List<String> largos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
        System.out.println("Libros con más de 300 páginas: " + largos);

        //Promedio de páginas
        double promedioPaginas = libros.stream()
                .collect(averagingInt(Libro::getPaginas));
        System.out.println("Promedio de páginas: " + promedioPaginas);

        //Agrupar por autor y contar libros
        Map<String, Long> cantidadPorAutor = libros.stream()
                .collect(groupingBy(Libro::getAutor, counting()));
        System.out.println("Cantidad de libros por autor: " + cantidadPorAutor);

        //Libro más caro
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .ifPresent(l -> System.out.println("Libro más caro: " + l));
    }
}
