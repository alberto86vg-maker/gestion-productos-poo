// Interfaz que define un comportamiento común para productos que aceptan descuentos
public interface Descontable {
    // Método abstracto por defecto: obliga a las clases que implementen la interfaz a definirlo
    void aplicarDescuento(double porcentaje);
}