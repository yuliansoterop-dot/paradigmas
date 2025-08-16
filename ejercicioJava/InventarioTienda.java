import java.util.*;

// Clase que representa un producto con sus datos básicos
class Producto {
    String nombre;
    String categoria;
    double precio;
    int stock;
    int unidadesVendidas;

    public Producto(String nombre, String categoria, double precio, int stock, int unidadesVendidas) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.unidadesVendidas = unidadesVendidas;
    }
}

public class InventarioTienda {
    public static void main(String[] args) {
        // Lista de productos (normalmente estaría en una BD pero aquí lo hago manual)
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Televisor", "Electronics", 1500, 3, 10));
        productos.add(new Producto("Laptop", "Electronics", 3500, 5, 4));
        productos.add(new Producto("Aspiradora", "Home", 800, 2, 3));
        productos.add(new Producto("Refrigerador", "Home", 2500, 7, 1));
        productos.add(new Producto("Smartphone", "Electronics", 2000, 0, 8));
        productos.add(new Producto("Silla Gamer", "Home", 500, 4, 6));

        // 1. Mostrar productos de categoría Electronics con stock > 0, ordenados por nombre
        System.out.println("=== Electrónicos con stock > 0 ===");
        productos.stream()
                .filter(p -> p.categoria.equals("Electronics") && p.stock > 0)
                .sorted(Comparator.comparing(p -> p.nombre))
                .forEach(p -> System.out.println(p.nombre + " - Stock: " + p.stock));

        // 2. Aumentar 10% el precio de productos "Home" con stock < 5
        for (Producto p : productos) {
            if (p.categoria.equals("Home") && p.stock < 5) {
                p.precio = p.precio * 1.10; // incremento
            }
        }

        // 3. Calcular ingresos totales por categoría (precio * unidades vendidas)
        Map<String, Double> ingresosPorCategoria = new HashMap<>();
        for (Producto p : productos) {
            double ingreso = p.precio * p.unidadesVendidas;
            ingresosPorCategoria.put(p.categoria,
                    ingresosPorCategoria.getOrDefault(p.categoria, 0.0) + ingreso);
        }

        // 4. Buscar la categoría con mayor ingreso
        String categoriaMayor = "";
        double mayorIngreso = 0;
        for (Map.Entry<String, Double> entry : ingresosPorCategoria.entrySet()) {
            if (entry.getValue() > mayorIngreso) {
                mayorIngreso = entry.getValue();
                categoriaMayor = entry.getKey();
            }
        }
        System.out.println("\nCategoría con mayor ingreso: " + categoriaMayor + " ($" + mayorIngreso + ")");

        // 5. Mostrar lista de productos ordenados por precio desc, y stock asc si empatan en precio
        System.out.println("\n=== Productos ordenados por precio y stock ===");
        productos.stream()
                .sorted(Comparator.comparingDouble((Producto p) -> p.precio).reversed()
                        .thenComparingInt(p -> p.stock))
                .forEach(p -> System.out.println(p.nombre + " - $" + p.precio + " - Stock: " + p.stock));
    }
}
