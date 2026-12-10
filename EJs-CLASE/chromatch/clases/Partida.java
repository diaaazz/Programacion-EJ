package clases;

public class Partida {

    private static final int PUNTOS_FICHA = 10;

    private String nombre;
    private int puntuacion;
    private Tablero tablero;
    private int objetivo;
    private int movimientosRestantes;
    private int movimientosMaximos;

    public Partida(String nombre, int dimension, int objetivo, int movimientosMaximos) {
        tablero = new Tablero(dimension);
        tablero.rellenarHuecos();
        tablero.resolverCombinaciones();

        this.nombre = nombre;
        this.puntuacion = 0;

        if (objetivo > 0) {
            this.objetivo = objetivo;
        }else {
            throw new IllegalArgumentException("objetivo debe ser mayor que 0");
        }

        if (movimientosMaximos > 0) {
            this.movimientosRestantes = movimientosMaximos;
            this.movimientosMaximos = movimientosMaximos;
        }else {
            throw new IllegalArgumentException("movimientosMaximos debe ser mayor que 0");
        }

    }

    public void mostrar() {
        int largoPlano = (tablero.getDimension() * 2) + 1;
        int copiaPuntuacion = this.puntuacion;
        String textoPlano = "CHROMATCH";
        String titulo = "CHROMA\033[33mTCH\033[0m";
        System.out.print("   ");
        for (int i = 0; i < ((largoPlano) - textoPlano.length()) / 2; i++) {
            System.out.print(" ");
        }

        System.out.println(titulo);
        System.out.print(" ");
        System.out.println(tablero.lineaSeparar("", ""));
        tablero.mostrarTablero();

        System.out.print("\033[32m   ");
        mostrarBarra(this.puntuacion, this.objetivo, largoPlano);

        System.out.print("\033[33m\n   ");
        mostrarBarra(this.movimientosRestantes, this.movimientosMaximos, largoPlano);

        System.out.println("\033[0m");

    }

    private void mostrarBarra(int valor, int maximo, int largo) {
        int llenos = valor * largo / maximo;
        if (llenos > largo) {
            llenos = largo;
        }

        for (int i = 0; i < largo; i++) {
            if (i < llenos) {
                System.out.print("\u2588");
            } else {
                System.out.print("\u2591");
            }
        }
    }

    public int realizarMovimiento(Coordenada a, Coordenada b) {
        int eliminadas;
        tablero.intercambiarFichas(a, b);
        eliminadas = tablero.resolverCombinaciones();
        this.puntuacion += eliminadas * PUNTOS_FICHA;
        if (eliminadas > 0) {
            movimientosRestantes--;
        }
        return eliminadas;
    }

    public boolean haGanado() {
        return puntuacion >= objetivo;
    }

    public boolean haFinalizado() {
        return movimientosRestantes <= 0 || haGanado();
    }

}
