import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    String[] gabarito = new String[8];
    String[] provaAluno = new String[8];
    int[] numerosAlunos = new int[10];
    int[] notasAlunos = new int[10];
    double percAprovacao;
    int contAprovado = 0;

    for (int i = 0; i < 8; i++){
        System.out.println("Digite o gabarito da questão "+(i+1)+": ");
        String resposta = entrada.nextLine();
        gabarito[i] = resposta;
    }

    for (int i = 0; i < 10; i++){
        System.out.println("Digite o número do aluno: ");
        int numeroAluno = entrada.nextInt();
        String correcao = entrada.nextLine();
        numerosAlunos[i] = numeroAluno;

        for (int j = 0; j < 8; j++){
            System.out.println("Digite a resposta do aluno "+(i+1)+" para a questão "+ (j+1)+": ");
            String resposta = entrada.nextLine();
            provaAluno[j] = resposta;
        }

        int notaAluno = Functions.aprovacao(gabarito, provaAluno);
        notasAlunos[i] = notaAluno;
        if (notaAluno >= 6){
            contAprovado++;
        }
    }

    for (int i = 0; i < 10; i++){
        System.out.println("Número do Aluno: "+ numerosAlunos[i]);
        System.out.println("Nota do Aluno: "+ notasAlunos[i]);
        System.out.println();
    }

    percAprovacao = (contAprovado / 10) * 100;
    System.out.println("Percentual de aprovações: "+ percAprovacao +"%");

}
