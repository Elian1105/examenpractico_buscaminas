import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CasillaTest {

    @Test
    void iniciaSinMinaYTapada() {
        Casilla casilla = new Casilla();

        assertFalse(casilla.esMina());
        assertFalse(casilla.estaDescubierta());
        assertEquals(0, casilla.getMinasAdyacentes());
    }

    @Test
    void permiteAsignarMina() {
        Casilla casilla = new Casilla();

        casilla.setMina(true);

        assertTrue(casilla.esMina());
    }

    @Test
    void descubrirMarcaLaCasillaComoDescubierta() {
        Casilla casilla = new Casilla();

        casilla.descubrir();

        assertTrue(casilla.estaDescubierta());
    }

    @Test
    void permiteGuardarMinasAdyacentes() {
        Casilla casilla = new Casilla();

        casilla.setMinasAdyacentes(3);

        assertEquals(3, casilla.getMinasAdyacentes());
    }
}