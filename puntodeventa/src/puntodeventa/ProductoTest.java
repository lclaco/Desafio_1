package puntodeventa;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class ProductoTest {
    @Test void conservaAtributos() { Producto p = new Producto("P1", "Producto", 1000); assertEquals("P1", p.getCodigo()); assertEquals("Producto", p.getNombre()); assertEquals(1000, p.getPrecio()); }
}
