public class ComprobarDirecciones {

    private static final int DIM = 4 ;
    private static final int[][] DIRECCIONES = { {-1, -1}, {-1, 1}, {1, -1}, {1, 1}, {-1, 0}, {1, 0}, {0, -1}, {0, 1} } ;

    public static void main(String[] args) {

        int fila ;
        int columna ;
        int total ;
        int[][] matriz = new int[DIM][DIM] ;



        rellenar(matriz) ;
        mostrar(matriz);

        System.out.print("Introduce fila: ") ;
        fila = Integer.parseInt(System.console().readLine()) ;

        System.out.print("Introduce columna: ") ;
        columna = Integer.parseInt(System.console().readLine()) ;

        total = contarIguales(matriz, fila, columna) ;

        System.out.printf("Hay %d valores iguales.\n", total) ;



    }

    private static void rellenar(int[][] matriz) {

        for(int fil=0; fil < DIM; fil++) {
            for(int col=0; col < DIM; col++) {
                matriz[fil][col] = (int) (Math.random()*5) ;
            }
        }
    }


    private static void mostrar(int[][] matriz) {

        for(int fil=0; fil < DIM; fil++) {
            for(int col=0; col < DIM; col++) {
                System.out.printf(" %2d ", matriz[fil][col]) ;
            }

            System.out.println();
        }
    }

    /**
     * @param fila
     * @param columna
     * @return
     */
    private static boolean checkCoordenadas(int fila, int columna) {
        return (fila >= 0) && (fila < DIM) && (columna >= 0) && (columna < DIM) ;
    }

    /**
     * @param matriz
     * @param fila
     * @param columna
     * @return
     */
    private static int contarIguales(int[][] matriz, int fila, int columna) {

        int fil ;
        int col ;
        int total = 0 ;
        int valor = matriz[fila][columna] ;

        for(int[] vector : DIRECCIONES ) {

            fil = fila + vector[0] ;
            col = columna + vector[1] ;

            if (checkCoordenadas(fil, col) && (matriz[fil][col] == valor))  total++ ;
        }

        return total ;
    }




}