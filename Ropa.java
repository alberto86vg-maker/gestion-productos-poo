// Subclase derivada de Producto que también implementa la interfaz Descontable
public class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return this.precio;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        double factor = 1.0 - (porcentaje / 100.0);
        this.precio = this.precio * factor;
        System.out.println("Descuento del " + porcentaje + "% aplicado a prenda talla " + talla + ": " + nombre);
    }
}