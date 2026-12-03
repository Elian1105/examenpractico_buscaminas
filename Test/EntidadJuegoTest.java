import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EntidadJuegoTest {

    private static class EntidadJuegoPrueba extends EntidadJuego {

        public EntidadJuegoPrueba(String nombre) {
            super(nombre);
        }
    }

    @Test
    void constructorGuardaElNombre() {
        EntidadJuego entidad = new EntidadJuegoPrueba("Ana");

        assertEquals("Ana", entidad.getNombre());
    }
}