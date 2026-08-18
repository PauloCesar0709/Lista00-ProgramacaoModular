import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Digite três números: ");
    int x = entrada.nextInt();
    int y = entrada.nextInt();
    int z = entrada.nextInt();

    int[] numeros = new int[3];
    numeros[0] = x;
    numeros[1] = y;
    numeros[2] = z;

    int maior = x;
    int menor = x;

    for (int i = 1; i < numeros.length; i++){
        if (numeros[i] > maior) {
            maior = numeros[i];
        } else {
            if (numeros[i] < menor){
                menor = numeros[i];
            }
        }
    }

    System.out.println();
    System.out.println(maior);
    System.out.println(menor);
    System.out.println();

    if (x == maior || x == menor){
        System.out.println(x +" está fora do intervalo");
    } else {
        System.out.println(x +" está dentro do intervalo");
    }

    if (x % y == 0 && x % z == 0){
        System.out.println(x +" é divisível por "+ y +" e por "+ z);
    } else {
        System.out.println(x +" não é divisível nem por "+ y +" nem por "+ z);
    }
}
