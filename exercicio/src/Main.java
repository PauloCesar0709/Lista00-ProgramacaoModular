import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    System.out.print("Digite o tamanho de X: ");
    int n = entrada.nextInt();

    System.out.print("Digite o tamanho de Y: ");
    int m = entrada.nextInt();

    int[] X = new int[n];
    int[] Y = new int[m];
    int[] Z = new int[n + m];

    System.out.println("\nDigite os elementos de X: ");
    for (int i = 0; i < n; i++) {
        System.out.print("X[" + (i+1) + "]: ");
        X[i] = entrada.nextInt();
    }

    System.out.println("\nDigite os elementos de Y: ");
    for (int i = 0; i < m; i++) {
        System.out.print("Y[" + (i+1) + "]: ");
        Y[i] = entrada.nextInt();
    }

    int tamanhoZ = 0;

    for (int i = 0; i < n; i++) {
        if (!Functions.existe(Z, tamanhoZ, X[i])) {
            Z[tamanhoZ] = X[i];
            tamanhoZ++;
        }
    }

    for (int i = 0; i < m; i++) {
        if (!Functions.existe(Z, tamanhoZ, Y[i])) {
            Z[tamanhoZ] = Y[i];
            tamanhoZ++;
        }
    }

    System.out.println("\nVetor união Z:");
    for (int i = 0; i < tamanhoZ; i++) {
        System.out.print(Z[i] + " ");
    }




}
