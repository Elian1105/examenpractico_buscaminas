import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;

import org.junit.jupiter.api.Test;

public class JuegoTest {

    @Test
    void constructorInicializaJugadorYTablero() throws Exception {

        Juego juego = new Juego();

        Field campoJugador = Juego.class.getDeclaredField("jugador");
        campoJugador.setAccessible(true);
        Jugador jugador = (Jugador) campoJugador.get(juego);

        Field campoTablero = Juego.class.getDeclaredField("tablero");
        campoTablero.setAccessible(true);
        Tablero tablero = (Tablero) campoTablero.get(juego);

        assertNotNull(jugador);
        assertNotNull(tablero);
    }

    @Test
    void jugadorTieneNombreCorrecto() throws Exception {

        Juego juego = new Juego();

        Field campoJugador = Juego.class.getDeclaredField("jugador");
        campoJugador.setAccessible(true);

        Jugador jugador = (Jugador) campoJugador.get(juego);

        assertEquals("Jugador", jugador.getNombre());
    }
}