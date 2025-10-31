import entidades.Producto;
import java.util.*;

import static java.util.stream.Collectors.*;

public class Caso2Productos {
    public static void main(String[] args) {
        List<Producto> productos = List.of(
                new Producto("Monitor", "Electrónica", 150.0, 10),
                new Producto("Mouse", "Electrónica", 50.0, 100),
                new Producto("Silla", "Muebles", 300.0, 5),
                new Producto("Mesa", "Muebles", 120.0, 8),
                new Producto("Café", "Alimentos", 90.0, 50)
        );

        //Productos con precio > 100
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println("Productos > 100: " + caros);

        //Agrupar por categoría y calcular stock total
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(groupingBy(Producto::getCategoria, summingInt(Producto::getStock)));
        System.out.println("Stock por categoría: " + stockPorCategoria);

        //Generar un String con nombre y precio
        String resumen = productos.stream()
                .map(p -> p.getNombre() + " $" + p.getPrecio())
                .collect(joining("; "));
        System.out.println("Resumen: " + resumen);

        //Calcular precio promedio general y por categoría
        double promedioGeneral = productos.stream()
                .collect(averagingDouble(Producto::getPrecio));
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(groupingBy(Producto::getCategoria, averagingDouble(Producto::getPrecio)));

        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Promedio por categoría: " + promedioPorCategoria);
    }
}
