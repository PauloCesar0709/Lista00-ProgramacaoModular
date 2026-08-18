import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Digite o número de matrículas em Programação Modular: ");
    int nModular = entrada.nextInt();

    int[] matriculasModular = new int[nModular];

    for (int i = 0; i < matriculasModular.length; i++){
        System.out.println("Digite o número de matrícula: ");
        int matricula = entrada.nextInt();
        matriculasModular[i] = matricula;
    }

    System.out.println("Agora digite o número de matrículas em Cálculo: ");
    int nCalculo = entrada.nextInt();

    int[] matriculasCalculo = new int[nCalculo];

    for (int i = 0; i < matriculasCalculo.length; i++){
        System.out.println("Digite o número da matrícula: ");
        int matricula = entrada.nextInt();
        matriculasCalculo[i] = matricula;
    }

    int[] matriculasIguais = new int[nModular];

    for (int i = 0; i < matriculasModular.length; i++){
        for (int j = 0; j < matriculasCalculo.length; j++){
            if (matriculasModular[i] == matriculasCalculo[j]){
                matriculasIguais[i] = matriculasCalculo[j];
            }
        }
    }

    for (int i = 0; i < matriculasIguais.length; i++){
        System.out.println(matriculasIguais[i]);
    }


}
