package esan.ps;

public class CalculadoraCarrito {

    // Lucero — calcularSubtotal
    public double calcularSubtotal(double precioUnitario, int cantidad) {
        if (precioUnitario < 0 || cantidad < 0)
            throw new IllegalArgumentException("Valores no pueden ser negativos");
        return precioUnitario * cantidad;
    }

    // Jose — aplicarDescuento
    public double aplicarDescuento(double subtotal, double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100)
            throw new IllegalArgumentException("Porcentaje inválido");
        return subtotal - (subtotal * porcentaje / 100);
    }

    // David (TÚ) — calcularIGV
    public double calcularIGV(double subtotal) {
        if (subtotal < 0)
            throw new IllegalArgumentException("Subtotal no puede ser negativo");
        return subtotal * 0.18;
    }

    // Ana — validarCantidad
    public boolean validarCantidad(int cantidad) {
        return cantidad > 0 && cantidad <= 99;
    }

    // Ruben — calcularEnvio
    public double calcularEnvio(double subtotal) {
        if (subtotal <= 0)
            throw new IllegalArgumentException("Subtotal inválido");
        return subtotal >= 100 ? 0.0 : 15.0;
    }
}