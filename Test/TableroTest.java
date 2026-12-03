import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TableroTest {

    @Test
    void creaTodasLasCasillas() {
        Tablero tablero = new Tablero(9, 9, 10);

        for (int fila = 0; fila < 9; fila++) {
            for (int columna = 0; columna < 9; columna++) {
                assertNotNull(tablero.getCasilla(fila, columna));
            }
        }
    }

    @Test
    void colocaLaCantidadSolicitadaDeMinas() {
        int cantidadMinas = 10;
        Tablero tablero = new Tablero(9, 9, cantidadMinas);
        int minasEncontradas = 0;

        for (int fila = 0; fila < 9; fila++) {
            for (int columna = 0; columna < 9; columna++) {
                if (tablero.getCasilla(fila, columna).esMina()) {
                    minasEncontradas++;
                }
            }
        }

        assertEquals(cantidadMinas, minasEncontradas);
    }

    @Test
    void calculaValoresAdyacentesDentroDelRango() {
        Tablero tablero = new Tablero(9, 9, 10);

        for (int fila = 0; fila < 9; fila++) {
            for (int columna = 0; columna < 9; columna++) {
                int adyacentes = tablero.getCasilla(fila, columna)
                                       .getMinasAdyacentes();

                assertTrue(adyacentes >= 0 && adyacentes <= 8);
            }
        }
    }
}