import java.util.Random;

public class Tablero {

    private Casilla[][] tablero;
    private int filas;
    private int columnas;
    private int minas;

    public Tablero(int filas, int columnas, int minas) {
        this.filas = filas;
        this.columnas = columnas;
        this.minas = minas;

        tablero = new Casilla[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = new Casilla();
            }
        }

        colocarMinas();
        calcularAdyacentes();
    }

    private void colocarMinas() {

        Random random = new Random();
        int colocadas = 0;

        while (colocadas < minas) {

            int fila = random.nextInt(filas);
            int columna = random.nextInt(columnas);

            if (!tablero[fila][columna].esMina()) {
                tablero[fila][columna].setMina(true);
                colocadas++;
            }
        }
    }

    private void calcularAdyacentes() {

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                if (tablero[i][j].esMina())
                    continue;

                int contador = 0;

                for (int f = -1; f <= 1; f++) {
                    for (int c = -1; c <= 1; c++) {

                        int nf = i + f;
                        int nc = j + c;

                        if (nf >= 0 && nf < filas &&
                            nc >= 0 && nc < columnas &&
                            tablero[nf][nc].esMina()) {

                            contador++;
                        }
                    }
                }

                tablero[i][j].setMinasAdyacentes(contador);
            }
        }
    }

    public Casilla getCasilla(int fila, int columna) {
        return tablero[fila][columna];
    }

}