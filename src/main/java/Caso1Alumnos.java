import entidades.Alumno;
import java.util.*;
import java.util.stream.*;

public class Caso1Alumnos {
    public static void main(String[] args) {
        List<Alumno> alumnos = List.of(
                new Alumno("Lucía", 8.5, "Matemática"),
                new Alumno("Juan", 6.5, "Matemática"),
                new Alumno("Marta", 9.0, "Historia"),
                new Alumno("Carlos", 7.5, "Historia"),
                new Alumno("Nicolás", 5.0, "Historia")
        );

        //Nombres de alumnos aprobados (nota ≥ 7)
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();
        System.out.println("Aprobados: " + aprobados);

        //Promedio general de notas
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
        System.out.println("Promedio general: " + promedio);

        //Agrupar alumnos por curso
        Map<String, List<Alumno>> porCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("Por curso: " + porCurso);

        //Obtener los 3 mejores promedios
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println("Top 3: " + top3);
    }
}

