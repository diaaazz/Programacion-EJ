import clases.Coordenada;
import clases.Partida;
import clases.Tablero;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final int DIMENSION = 8;

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        try {
            jugarPartida(entrada, iniciarPartida(entrada));
        }catch (InputMismatchException ime ) {
            System.out.println("TIPO DE DATO INCORRECTO");
        }


        System.out.println();
        entrada.close();

    }

    private static Coordenada[] leerMovimiento(Scanner entrada) {
        String[] coordenadas;
        String linea;
        boolean valido = true;
        Coordenada origen;
        Coordenada destino;
        Coordenada[] vector = new Coordenada[2];



        System.out.print("Movimiento > ");
        linea = entrada.nextLine();

        valido = !linea.equalsIgnoreCase("Q");

        if (valido) {

            coordenadas = linea.split(" ");

            if (coordenadas.length != 2) {
                System.out.println("Deben introducirse dos coordenadas");
            }else {

                try {
                    origen = new Coordenada( coordenadas[0] );
                    destino = new Coordenada( coordenadas[1] );

                    System.out.println("Origen: " + origen);
                    System.out.println("Destino: " + destino);
                    vector[0] = origen;
                    vector[1] = destino;
                } catch (IllegalArgumentException iae) {
                    System.out.println(iae.getMessage());
                }

            }

        }else {
            vector = null;
        }


        return vector;
    }

    private static Partida iniciarPartida(Scanner entrada) {
        String nombre;

        System.out.print("Introduce tu nombre de usuario: ");
        nombre = entrada.next();

        return new Partida(nombre, DIMENSION, 1000, 25);
    }

    private static void jugarPartida(Scanner entrada, Partida partida) {
        Coordenada[] movimiento = null;

        // limpiar los espacios
        entrada.nextLine();
        do {
            try {
                partida.mostrar();
                movimiento = leerMovimiento(entrada);
                if (movimiento != null) {
                    System.out.printf("Fichas eliminadas: %d", partida.realizarMovimiento(movimiento[0], movimiento[1]));
                }


                System.out.println();

            }catch (IllegalArgumentException iae) {
                System.out.println(iae.getMessage());
            }

        }while (movimiento != null && !partida.haFinalizado());

        if (partida.haGanado()) {
            System.out.println("Felicidades! Has ganado la partida");
        }else {
            System.out.println("Lo siento, has perdido.");
        }


    }


}

