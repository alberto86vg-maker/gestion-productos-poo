import java.util.ArrayList;
import java.util.List;

// Clase principal para probar el polimorfismo en el sistema de gestión de inventarios
public class Principal {
    public static void main(String[] args) {
        // Lista polimórfica de tipo Producto que almacena distintos tipos de objetos derivados
        List<Producto> inventario = new ArrayList<>();

        ProductoElectronico laptop = new ProductoElectronico("Laptop Gamer", 15000.0, 4, 12);
        Alimento leche = new Alimento("Leche Entera 1L", 28.0, 20, 3);
        Ropa chamarra = new Ropa("Chamarra Invierno", 950.0, 8, "M");

        // Aplicamos descuentos usando la referencia de la interfaz Descontable
        Descontable prodDescontable1 = laptop;
        Descontable prodDescontable2 = chamarra;
        prodDescontable1.aplicarDescuento(10);
        prodDescontable2.aplicarDescuento(15);

        inventario.add(laptop);
        inventario.add(leche);
        inventario.add(chamarra);

        System.out.println("\n=== REPORTE POLIMÓRFICO DE INVENTARIO ===");
        // Cada objeto ejecuta su propia versión de calcularPrecioFinal() dentro de mostrarResumen()
        for (Producto p : inventario) {
            p.mostrarResumen();
            System.out.println("----------------------------------------");
        }
    }
}