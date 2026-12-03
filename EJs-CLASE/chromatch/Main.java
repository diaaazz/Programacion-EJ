import clases.Tablero;

public class Main {
    public static void main(String[] args) {
        Tablero tablero = new Tablero(10);
        tablero.rellenarHuecos();
        tablero.mostrarTablero();
    }
}