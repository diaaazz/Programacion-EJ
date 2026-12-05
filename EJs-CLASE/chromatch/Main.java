import clases.Coordenada;
import clases.Partida;
import clases.Tablero;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Tablero tablero = new Tablero(5);
        Coordenada cord = new Coordenada("c2");
        Partida p = new Partida("david", 6);

        Scanner entrada = new Scanner(System.in);

        p.mostrar();


        entrada.close();

    }

    private static Coordenada[] leerMovimiento(Scanner entrada, Tablero tablero) {
        String[] coordenadas;
        String linea;
        boolean valido = true;
        Coordenada origen;
        Coordenada destino;
        Coordenada[] vector = new Coordenada[2];


        do {

            System.out.print("Movimiento > ");
            linea = entrada.nextLine();

            valido = !linea.equalsIgnoreCase("Q");

            if (valido) {

                coordenadas = linea.split(" ");

                if (coordenadas.length != 2) {
                    System.out.printf("Deben introducirse dos coordenadas\n");
                }else {

                    try {
                        origen = new Coordenada( coordenadas[0] );
                        destino = new Coordenada( coordenadas[1] );

                        System.out.println("Origen: " + origen);
                        System.out.println("Destino: " + destino);

                    } catch (IllegalArgumentException iae) {
                        System.out.println(iae.getMessage());
                    }

                }

            }

        }while (valido);

        return vector;
    }

}

