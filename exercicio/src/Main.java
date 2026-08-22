import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    double[] valorUnitario = new double[10];
    int[] quantidadeVendida = new int[10];
    double valorTotal = 0.0, valorComissao;
    double maior = 0, maiorValorUnitario = 0;
    int indiceMaior = 0;

    for (int i = 0; i < 10; i++){
        System.out.println("\nDigite o valor unitário do objeto "+(i+1)+": ");
        double valor = entrada.nextDouble();
        valorUnitario[i] = valor;
    }
    for (int i = 0; i < 10; i++){
        System.out.println("\nDigite a quantidade vendida do objeto "+(i+1)+" :");
        int qntd = entrada.nextInt();
        quantidadeVendida[i] = qntd;
    }

    for (int i = 0; i < valorUnitario.length; i++){
        for (int j = 0; j < quantidadeVendida.length; j++){
            if (i == j){
                double valor = valorUnitario[i] * quantidadeVendida[j];
                valorTotal += valor;
                if (valor > maior){
                    maior = valor;
                    maiorValorUnitario = valorUnitario[i];
                    indiceMaior = i;
                }
                System.out.println("\nObjeto: "+(i+1)+" | Valor unitário: "+valorUnitario[i]+" | Quantidade vendida: "+quantidadeVendida[j]+" | Valor total da venda: "+valor);
            }
        }
    }

    valorComissao = valorTotal * 0.05;

    System.out.printf("\nValor total das vendas: "+"%.2f",valorTotal);
    System.out.println();
    System.out.printf("Comissão do vendedor: "+"%.2f",valorComissao);
    System.out.println();
    System.out.println("Valor unitário do objeto mais vendido: "+maiorValorUnitario);
    System.out.println("Indice do objeto mais vendido: "+(indiceMaior+1));
}
