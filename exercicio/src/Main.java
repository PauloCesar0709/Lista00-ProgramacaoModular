import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Digite um número: ");
    int n = entrada.nextInt();

    int resultado = Functions.fatorial(n);

    System.out.println("O fatorial de "+ n +" é: "+ resultado);
}
