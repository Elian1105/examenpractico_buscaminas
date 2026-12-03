import static org.junit.jupiter.api.Assertions.*;import org.junit.jupiter.api.Test;

class JugadorTest {

    @Test
    void constructorGuardaElNombre() {
        Jugador jugador = new Jugador("Ana");

        assertEquals("Ana", jugador.getNombre());
    }
}
