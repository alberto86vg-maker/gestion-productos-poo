// Subclase derivada de Producto e implementa Descontable para aplicar rebajas
public class ProductoElectronico extends Producto implements Descontable {
    private int garantiaMeses;

    // Constructor que reutiliza el constructor de la clase abstracta mediante super()
    public ProductoElectronico(String nombre, double precio, int stock, int garantiaMeses) {
        super(nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación polimórfica del método abstracto de Producto (incluye 16% IVA)
    @Override
    public double calcularPrecioFinal() {
        return this.precio * 1.16;
    }

    // Implementación del método definido en la interfaz Descontable
    @Override
    public void aplicarDescuento(double porcentaje) {
        double factor = 1.0 - (porcentaje / 100.0);
        this.precio = this.precio * factor;
        System.out.println("Descuento del " + porcentaje + "% aplicado a " + nombre + " (Garantía: " + garantiaMeses + " meses).");
    }
}