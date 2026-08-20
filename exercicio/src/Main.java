import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    double[] temperaturas = new double[12];
    double maior = temperaturas[0], menor = temperaturas[0];
    int indiceMaior = 0, indiceMenor = 0;

    for (int i = 0; i < 12; i++){
        System.out.print("Digite a temperatura do mês "+(i+1)+": ");
        double temp = entrada.nextDouble();
        temperaturas[i] = temp;
        if (temp > maior){
            maior = temp;
            indiceMaior = i;
        } else {
            if (temp < menor){
                menor = temp;
                indiceMenor = i;
            }
        }
    }

    System.out.println("Maior temperatura: "+maior+" | Mês: "+meses[indiceMaior]);
    System.out.println("Menor temperatura: "+menor+" | Mês: "+meses[indiceMenor]);


}
