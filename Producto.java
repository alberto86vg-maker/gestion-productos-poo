// Clase abstracta base: no puede instanciarse directamente, sirve como plantilla común
public abstract class Producto {
    // Atributos protegidos para que las subclases puedan acceder a ellos directamente
    protected String nombre;
    protected double precio;
    protected int stock;

    // Constructor común para inicializar los datos básicos de cualquier producto
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método abstracto: cada subclase debe implementar su propia regla de precio final
    public abstract double calcularPrecioFinal();

    // Método concreto que aprovecha el polimorfismo al invocar calcularPrecioFinal() según el objeto real
    public void mostrarResumen() {
        System.out.println("Producto: " + nombre + " | Stock: " + stock + " | Precio base: $" + precio);
        System.out.println("Precio final calculado: $" + calcularPrecioFinal());
    }

    public String getNombre() {
        return nombre;
    }
}