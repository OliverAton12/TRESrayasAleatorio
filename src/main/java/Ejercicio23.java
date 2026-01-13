import java.util.Random;

public class Ejercicio23 {

    public static void main(String[] args) {

        char[][] tablero = new char[3][3];

        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }

        Random random = new Random();

        
        int cruces = 0;
        while (cruces < 3) {
            int fila = random.nextInt(3);
            int columna = random.nextInt(3);

            if (tablero[fila][columna] == ' ') {
                tablero[fila][columna] = 'X';
                cruces++;
            }
        }

        
        int circulos = 0;
        while (circulos < 3) {
            int fila = random.nextInt(3);
            int columna = random.nextInt(3);

            if (tablero[fila][columna] == ' ') {
                tablero[fila][columna] = 'O';
                circulos++;
            }
        }

        
        System.out.println("TABLERO FINAL DEL TRES EN RAYA\n");

        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j]);
                if (j < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }
}

