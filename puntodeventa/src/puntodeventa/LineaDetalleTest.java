package puntodeventa;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class LineaDetalleTest {
    @Test void calculaSubtotal() { assertEquals(3000, new LineaDetalle(3, new Producto("P1", "Producto", 1000)).calcularSubTotal()); }
}
