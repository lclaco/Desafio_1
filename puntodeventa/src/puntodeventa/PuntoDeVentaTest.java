package puntodeventa;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class PuntoDeVentaTest {
    @Test void opcionSalidaDefinida() { assertEquals(7, PuntoDeVenta.OPCION_MENU_SALIR); }
}
