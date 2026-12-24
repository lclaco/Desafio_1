package puntodeventa;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class VentaTest {
    @Test void sumaDetalles() { Venta venta = new Venta(); assertEquals(0, venta.calcularTotal()); venta.agregarLineaDetalle(new LineaDetalle(2, new Producto("P1", "Producto", 1000))); assertEquals(2000, venta.calcularTotal()); }
}
