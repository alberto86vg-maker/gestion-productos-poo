// Subclase derivada de Producto enfocada en productos perecederos
public class Alimento extends Producto {
    private int diasCaducidad;

    public Alimento(String nombre, double precio, int stock, int diasCaducidad) {
        super(nombre, precio, stock);
        this.diasCaducidad = diasCaducidad;
    }

    // Si quedan 5 días o menos para caducar, aplica 20% de rebaja automática en el precio final
    @Override
    public double calcularPrecioFinal() {
        if (diasCaducidad <= 5) {
            return this.precio * 0.80;
        }
        return this.precio;
    }
}