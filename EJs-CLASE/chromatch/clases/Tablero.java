package clases;

public class Tablero {
    private final int VACIO = 0;

    private final String SIMBOLO_FICHA = "\u25CF";
    private final String SIMBOLO_VACIO = "\u25A1";

    private final int MINIMO = 5;
    private final int MAXIMO = 10;

    private final String RESET = "\u001B[0m";
    private final String BORRAR = "\u001B[H\u001B[2J";

    private final String[] COLORES = {
            "\u001B[90m",
            "\u001B[91m",
            "\u001B[94m",
            "\u001B[92m",
            "\u001B[93m",
            "\u001B[95m"
    };

    private int[][] tablero ;

    public Tablero(int n) {
        this.tablero = generarTablero(n);
    }

    private int[][] generarTablero(int n) {
        int[][] vector;

        if ((n < MINIMO)||(n > MAXIMO)) {
            throw new IllegalArgumentException("Los valores deben estar entre 5 y 10");
        }
        vector = new int[n][n];

        return vector;
    }

    private int numeroAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public int getDimension() {
        return this.tablero.length;
    }

    public boolean checkCoordenadas(int fila, int columna) {
        boolean valida = true;

        if (columna < 0 || columna >= getDimension()) {
            valida = false;
        }

        if (fila < 0 || fila >= getDimension()) {
            valida = false;
        }

        return valida;
    }

    public boolean checkCoordenadas(Coordenada cord) {
        boolean valida = true;

        if (cord.getColumna() < 0 || cord.getColumna() >= getDimension()) {
            valida = false;
        }

        if (cord.getFila() < 0 || cord.getFila() >= getDimension()) {
            valida = false;
        }

        return valida;
    }

    public boolean esVacia (int fila, int columna) {
        boolean vacia = false;

        if (this.tablero[fila][columna] == VACIO) {
            vacia = true;
        }

        return vacia;
    }

    public boolean esVacia (Coordenada cord) {
        boolean vacia = false;

        if (this.tablero[cord.getFila()][cord.getColumna()] == VACIO) {
            vacia = true;
        }

        return vacia;
    }

    private void colocarFicha(int fila, int columna) {

        if (checkCoordenadas(fila, columna) && esVacia(fila, columna)) {
            this.tablero[fila][columna] = numeroAleatorio(1,5);
        }

    }

    private void colocarFicha(Coordenada cord, int i) {

        if (checkCoordenadas(cord)) {
            this.tablero[cord.getFila()][cord.getColumna()] = i;
        }

    }

    public boolean rellenarHuecos() {
        boolean casillaRellenada = false;

        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {
                if (esVacia(i,j)) {
                    colocarFicha(i, j);
                    casillaRellenada = true;
                }
            }
        }
        return casillaRellenada;
    }

    public void mostrarTablero() {

        int actual;
        System.out.print("   ");
        for (int i = 0; i < this.tablero[0].length ; i++) {
            System.out.printf("%2c", i + 65);
        }
        System.out.println();

        System.out.println(lineaSeparar("┌", "┐"));
        for (int i = 0; i < this.tablero.length ; i++) {
            System.out.printf("%-2d│ ", i + 1);

            for (int j = 0; j < this.tablero[i].length ; j++) {
                actual = obtenerFicha(i,j);
                System.out.printf("%s%s ", COLORES[actual], actual > 0 ? SIMBOLO_FICHA : SIMBOLO_VACIO );

            }

            System.out.println(RESET + "│");

        }
        System.out.println(lineaSeparar("└", "┘"));
    }

    String lineaSeparar(String ini, String fin) {
        String cadena = "  " + ini;
        for (int i = 0; i < this.tablero[0].length ; i++) {
            cadena+= "──";
        }
        cadena += "─" + fin;
        return cadena;
    }

    public int obtenerFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public int obtenerFicha(Coordenada cord) {
        return this.tablero[cord.getFila()][cord.getColumna()];
    }

    private boolean sonAdyacentes(Coordenada a, Coordenada b) {
        int n = a.getFila() - 1;
        int s = a.getFila() + 1;
        int e = a.getColumna() + 1;
        int o = a.getColumna() - 1;
        return (b.getColumna() == a.getColumna() && (b.getFila() == n || b.getFila() == s)) || (b.getFila() == a.getFila() && (b.getColumna() == e || b.getColumna() == o));
    }

    public void intercambiarFichas(Coordenada a, Coordenada b) {
        int copia = obtenerFicha(a);

        if (sonAdyacentes(a,b)) {
            colocarFicha(a, obtenerFicha(b));
            colocarFicha(b, copia);
        }else {
            throw new IllegalArgumentException("Las coordenadas deben ser adyaccentes");
        }

    }

    private boolean[][] detectarCombinacionesHorizontales() {
        boolean[][] comprobarTablero = new boolean[getDimension()][getDimension()];
        int contador;

        for (int i = 0; i < getDimension() ; i++) {
            contador = 1;
            for (int j = 1; j < getDimension() ; j++) {

                if ((!esVacia(i,j)) && (obtenerFicha(i,j) == obtenerFicha(i, j - 1))) {
                    contador++;
                }else {
                    if (contador >= 3) {
                        for (int k = 1; k <= contador; k++) {
                            comprobarTablero[i][j - k] = true;
                        }
                    }
                    contador = 1;
                }

            }

            if (contador >= 3) {
                for (int k = 1; k <= contador; k++) {
                    comprobarTablero[i][getDimension() - k] = true;
                }
            }

        }

        return comprobarTablero;
    }

    private boolean[][] detectarCombinacionesVerticales() {
        boolean[][] comprobarTablero = new boolean[getDimension()][getDimension()];
        int contador;

        for (int i = 0; i < getDimension() ; i++) {
            contador = 1;
            for (int j = 1; j < getDimension() ; j++) {

                if ((!esVacia(j,i)) && (obtenerFicha(j,i) == obtenerFicha(j - 1, i))) {
                    contador++;
                }else {
                    if (contador >= 3) {
                        for (int k = 1; k <= contador; k++) {
                            comprobarTablero[j - k][i] = true;
                        }
                    }
                    contador = 1;
                }

            }

            if (contador >= 3) {
                for (int k = 1; k <= contador; k++) {
                    comprobarTablero[getDimension() - k][i] = true;
                }
            }

        }



        return comprobarTablero;
    }

    private boolean[][] detectarCombinaciones() {
        boolean[][] comprobarTablero = detectarCombinacionesHorizontales();
        boolean[][] comprobarVertical = detectarCombinacionesVerticales();

        for (int i = 0; i < getDimension() ; i++) {
            for (int j = 0; j < getDimension(); j++) {
                comprobarTablero[i][j] = comprobarTablero[i][j] || comprobarVertical[i][j];
            }
        }

        return comprobarTablero;

    }

    public int eliminarFichas(boolean[][] marcadas) {
        int contador = 0;

        for (int i = 0; i < getDimension(); i++) {
            for (int j = 0; j < getDimension(); j++) {
                if (marcadas[i][j] && !esVacia(i, j)) {
                    this.tablero[i][j] = VACIO;
                    contador++;
                }
            }
        }

        return contador;
    }

    public int resolverCombinaciones() {
        int eliminadas = eliminarFichas(detectarCombinaciones());
        aplicarGravedad();
        return eliminadas;
    }

    private void aplicarGravedad() {
        boolean hayHuecos = true;
        do {
            for (int i = 1; i < getDimension() ; i++) {
                for (int j = 0; j < getDimension() ; j++) {

                    if (esVacia(i,j)) {

                        for (int k = getDimension() - 1; k > 0 ; k--) {
                            if (esVacia(k,j )) {
                                this.tablero[k][j] = this.tablero[k - 1][j];
                                this.tablero[k - 1][j] = VACIO;
                            }
                        }

                    }

                }
            }


            hayHuecos = rellenarHuecos();
        }while (hayHuecos);


    }


}

