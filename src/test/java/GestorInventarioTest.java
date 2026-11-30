package test.java;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import main.java.GestorInventario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
    
class GestorInventarioTest {
/**
 * Divididos en tres partes: Arrange, Act y Assert. 
 * En la primera parte se crean los objetos necesarios para la prueba
 * En la segunda se ejecuta el método a probar 
 * En la tercera se comprueba que el resultado es el esperado.
 */
    @Test
    void aplicaDescuentoAdicionalSobreElSubtotalParaClienteFrecuente() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000.0, 10.0, true);

        // Assert
        assertEquals(855.0, resultado, 0.0001);
    }

    @Test
    void conservaElPrecioConDescuentoDeCeroPorCiento() {
        GestorInventario gestor = new GestorInventario();

        double resultado = gestor.calcularPrecioFinal(100.0, 0.0, false);

        assertEquals(100.0, resultado, 0.0001);
    }

    @Test
    void devuelveCeroConDescuentoDeCienPorCiento() {
        GestorInventario gestor = new GestorInventario();

        double resultado = gestor.calcularPrecioFinal(100.0, 100.0, false);

        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void rechazaUnDescuentoNegativo() {
        GestorInventario gestor = new GestorInventario();

        Executable calcular = () -> gestor.calcularPrecioFinal(100.0, -10.0, false);

        assertThrows(IllegalArgumentException.class, calcular);
    }

    @Test
    void rechazaUnDescuentoMayorACien() {
        GestorInventario gestor = new GestorInventario();

        Executable calcular = () -> gestor.calcularPrecioFinal(100.0, 101.0, false);

        assertThrows(IllegalArgumentException.class, calcular);
    }

    @Test
    void rechazaUnPrecioBaseNegativo() {
        GestorInventario gestor = new GestorInventario();
        // Guardo el método a probar en una variable de tipo Executable para poder comprobar que la excepción funcione.
        Executable calcular = () -> gestor.calcularPrecioFinal(-100.0, 10.0, false);

        assertThrows(IllegalArgumentException.class, calcular);
    }

    @Test
    void aceptaElStockExacto() {
        GestorInventario gestor = new GestorInventario();

        boolean resultado = gestor.hayStockSuficiente(5, 5);

        assertTrue(resultado);
    }

    @Test
    void rechazaElStockInsuficiente() {
        GestorInventario gestor = new GestorInventario();

        boolean resultado = gestor.hayStockSuficiente(4, 5);

        assertFalse(resultado);
    }

    @Test
    void devuelveNullConCategoriaNula() {
        GestorInventario gestor = new GestorInventario();

        String resultado = gestor.generarCodigoLote(null, 7);

        assertNull(resultado);
    }

    @Test
    void devuelveNullConCategoriaVacia() {
        GestorInventario gestor = new GestorInventario();

        String resultado = gestor.generarCodigoLote("", 7);

        assertNull(resultado);
    }

    @Test
    void devuelveNullConNumeroDeLoteCero() {
        GestorInventario gestor = new GestorInventario();

        String resultado = gestor.generarCodigoLote("ropa", 0);

        assertNull(resultado);
    }

    @Test
    void devuelveNullConNumeroDeLoteNegativo() {
        GestorInventario gestor = new GestorInventario();

        String resultado = gestor.generarCodigoLote("ropa", -1);

        assertNull(resultado);
    }
}