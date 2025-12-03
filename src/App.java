public class App {
    public static void pintarArray(int[] arry) {
        for (int i = 0; i < arry.length; i++) {
            System.out.print(arry[i] + " ");
        }
    }

    public static int[] copiaArray(int[] array) {
        int[] aux = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            aux[i] = array[i];
        }
        return aux;
    }

    public static int[] moverDerecha(int[] array, int desde, int hasta) {
        int[] aux = copiaArray(array);
        for (int i = hasta; i > desde; i--) {
            aux[i] = aux[i - 1];
        }
        if (hasta == array.length - 1) {
            aux[0] = array[array.length - 1];
        }
        return aux;
    }

    public static void main(String[] args) throws Exception {
        int[] num = { 20, 5, 7, 4, 32, 9, 2, 14, 11, 6 };
        System.out.println("Array inicial");
        pintarArray(num);
        System.out.println();

        int inicial = Integer.parseInt(System.console().readLine("Posicion inicial "));
        int fin = Integer.parseInt(System.console().readLine("Posicion final "));

        int numfin = num[inicial];
        num = moverDerecha(num, 0, inicial);
        num = moverDerecha(num, fin, 9);
        num[fin] = numfin;
        pintarArray(num);
    }
}
