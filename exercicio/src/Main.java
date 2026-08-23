import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    int soma_pares = 0, cont_impares = 0;
    int[] numeros = new int[6];

    for (int i = 0; i < 6; i++){
        System.out.println("Digite um número inteiro: ");
        int num = entrada.nextInt();
        numeros[i] = num;
        if (num % 2 == 0){
            soma_pares += num;
        } else {
            cont_impares ++;
        }
    }

    for (int i = 0; i < numeros.length; i++){
        if (numeros[i] % 2 == 0){
            System.out.println("Número par "+numeros[i]+" na posicão "+(i+1));
        } else {
            System.out.println("Número ímpar "+numeros[i]+" na posicão "+(i+1));
        }
    }

    System.out.println("Soma dos pares: "+soma_pares);
    System.out.println("Quantidade de números ímpares: "+cont_impares);
}
