public class Functions {
    public static int fatorial(int n){
        if (n == 1){
            return 1;
        }

        return n * fatorial(n-1);
    }

    public static boolean existe(int[] vetor, int tamanho, int valor) {
        for (int i = 0; i < tamanho; i++) {
            if (vetor[i] == valor) {
                return true;
            }
        }
        return false;
    }
}
