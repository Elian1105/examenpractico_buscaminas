import java.util.Scanner;

public class Juego {

    private Tablero tablero;
    private Jugador jugador;

    public Juego() {
        jugador = new Jugador("Jugador");
        tablero = new Tablero(9, 9, 10);
    }

    public void iniciar() {

        Scanner sc = new Scanner(System.in);
        boolean jugando = true;

        while (jugando) {

            mostrarTablero();

            System.out.print("Fila (A-I): ");
            char filaLetra = sc.next().toUpperCase().charAt(0);

            System.out.print("Columna (1-9): ");
            int columna = sc.nextInt();

            int fila = filaLetra - 'A';
            columna--;

            Casilla casilla = tablero.getCasilla(fila, columna);

            if (casilla.esMina()) {

                System.out.println("¡BOOM! Has perdido");
                jugando = false;

            } else {

                casilla.descubrir();
            }
        }
    }

    private void mostrarTablero() {

        System.out.print("  ");

        for (int i = 1; i <= 9; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 0; i < 9; i++) {

            char letra = (char) ('A' + i);
            System.out.print(letra + " ");

            for (int j = 0; j < 9; j++) {

                Casilla c = tablero.getCasilla(i, j);

                if (c.estaDescubierta()) {

                    if (c.getMinasAdyacentes() == 0)
                        System.out.print("- ");
                    else
                        System.out.print(c.getMinasAdyacentes() + " ");

                } else {

                    System.out.print("X ");
                }
            }

            System.out.println();
        }
    }
}