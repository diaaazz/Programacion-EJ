package clases;

public class Partida {

    private static final int PUNTOS_FICHA = 10;

    private String nombre;
    private int puntuacion;
    private Tablero tablero;

    public Partida(String nombre, int dimension) {
        tablero = new Tablero(dimension);
        tablero.rellenarHuecos();
        tablero.resolverCombinaciones();

        this.nombre = nombre;
        this.puntuacion = 0;
    }

    public void mostrar() {
        String textoPlano = "CHROMATCH";
        String titulo = "CHROMA\033[33mTCH\033[0m";
        System.out.print("   ");
        for (int i = 0; i < (((tablero.getDimension() * 2) + 1) - textoPlano.length()) / 2; i++) {
            System.out.print(" ");
        }

        System.out.println(titulo);
        System.out.print(" ");
        System.out.println(tablero.lineaSeparar("", ""));
        tablero.mostrarTablero();


    }

    public int realizarMovimiento(Coordenada a, Coordenada b) {
        int eliminadas;
        tablero.intercambiarFichas(a, b);
        eliminadas = tablero.resolverCombinaciones();
        this.puntuacion += eliminadas * PUNTOS_FICHA;
        return eliminadas;
    }

}
