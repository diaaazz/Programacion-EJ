package clases;

public class Coordenada {

    private int fila;
    private int columna;


    /**
     * Si no sigue x condiciones IllegalArgumentException
     * a. Longitud 2 o mas
     * b. La columna esta representada por una letra entre A-Z
     * c. Recordad que las filas empiezan en 1 en el tablero y 0 en la matriz
     * d. Se admiten mayusculas y minusculas
     * @param coordenada
     */
    public Coordenada(String coordenada) {
        int letra;
        int caracter;
        int numero;
        int i;
        boolean soloDigitos;

        if (coordenada == null || coordenada.length() < 2) {
            throw new IllegalArgumentException("La coordenada debe tener al menos dos caracteres");
        }

        letra = coordenada.toUpperCase().charAt(0);
        if (letra < 65 || letra > 90) {
            throw new IllegalArgumentException("El primer caracter debe ser una letra entre A y Z");
        }

        soloDigitos = true;
        for (i = 1; i < coordenada.length(); i++) {
            caracter = coordenada.charAt(i);
            if (caracter < 48 || caracter > 57) {
                soloDigitos = false;
            }
        }

        if (!soloDigitos) {
            throw new IllegalArgumentException("Despues de la letra debe haber un numero");
        }

        try {
            numero = Integer.parseInt(coordenada.substring(1));
        } catch (NumberFormatException nfe) {
            throw new IllegalArgumentException("El numero de fila es demasiado grande");
        }

        if (numero < 1) {
            throw new IllegalArgumentException("La fila debe ser 1 o mayor");
        }

        this.columna = letra - 65;
        this.fila = numero - 1;
    }

    public int getColumna() {
        return columna;
    }

    public int getFila() {
        return fila;
    }

    @Override
    public String toString() {
        return "fila: " + getFila() + ", columna: " + getColumna();
    }
}
