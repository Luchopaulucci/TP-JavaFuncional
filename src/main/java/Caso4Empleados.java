import entidades.Empleado;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.*;

public class Caso4Empleados {
    public static void main(String[] args) {
        List<Empleado> empleados = List.of(
                new Empleado("Lucía", "Ventas", 2500, 30),
                new Empleado("Juan", "IT", 3000, 25),
                new Empleado("Marta", "IT", 3500, 28),
                new Empleado("Carlos", "RRHH", 1800, 40),
                new Empleado("Nicolás", "Ventas", 2700, 22)
        );

        //Empleados con salario > 2000 ordenados por salario descendente
        List<Empleado> bienPagos = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
        System.out.println("Salarios > 2000: " + bienPagos);

        //Salario promedio general
        double promedio = empleados.stream()
                .collect(averagingDouble(Empleado::getSalario));
        System.out.println("Salario promedio: " + promedio);

        //Agrupar por departamento y sumar salarios
        Map<String, Double> sumaPorDepto = empleados.stream()
                .collect(groupingBy(Empleado::getDepartamento, summingDouble(Empleado::getSalario)));
        System.out.println("Suma de salarios por departamento: " + sumaPorDepto);

        //Los 2 empleados más jóvenes
        List<String> jovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
        System.out.println("Empleados más jóvenes: " + jovenes);
    }
}
