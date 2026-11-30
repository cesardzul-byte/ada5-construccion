package main.java;

public class GestorInventario {
    /**
     * Calcula el precio final después de aplicar el descuento indicado
     * Los clientes frecuentes reciben un 5 % adicional sobre el subtotal que queda después del primer descuento
     *
     * @param precioBase precio del producto antes de aplicar descuentos
     * @param porcentajeDescuento porcentaje de descuento entre 0 y 100
     * @param esClienteFrecuente {@code true} si corresponde aplicar el descuento adicional
     * @return precio final despues de aplicar los descuentos correspondientes
     * @throws IllegalArgumentException si el precio base es negativo o el porcentaje de descuento esta fuera del intervalo permitido
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (!(porcentajeDescuento >= 0 && porcentajeDescuento <= 100)) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }
     /**
     * Determina si las existencias permiten atender la cantidad solicitada
     * Un stock igual a la cantidad solicitada es suficiente para cubrirla
     *
     * @param stockActual cantidad de unidades disponibles
     * @param cantidadSolicitada cantidad de unidades que se desea retirar
     * @return {@code true} si la cantidad solicitada es positiva y las existencias alcanzan para cubrirla, o {@code false} en los demás casos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un codigo de lote en el formato {@code CATEGORIA-NUMERO}.
     * La categoriaa se convierte a mayusculas y se eliminan sus espacios
     *
     * @param categoria nombre de la categoraa del producto
     * @param numero numero positivo que identifica el lote dentro de la categoria
     * @return codigo del lote, o {@code null} si la categoria es nula, esta vacaa o contiene solo espacios en blanco, o si el numero es menor o igual a cero
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}