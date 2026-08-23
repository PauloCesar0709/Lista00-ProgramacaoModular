import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

   String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
   double[][] faturamento = new double[12][4];
   double faturamento_total = 0, faturamento_mensal = 0;

   for (int i = 0; i < 12; i++){
       for (int j = 0; j < 4; j++){
           System.out.println("Digite o faturamento da loja na semana "+(j+1)+" do mês "+(i+1)+": ");
           double valor = entrada.nextDouble();
           faturamento[i][j] = valor;
           faturamento_total += valor;
       }
   }

   for (int i = 0; i < 12; i++){
       for (int j = 0; j < 4; j++){
           System.out.println("Faturamento da semana "+(j+1)+" do mês "+(i+1)+": "+faturamento[i][j]);
       }
   }
   for (int i = 0; i < 12; i++){
       for (int j = 0; j < 4; j++){
           faturamento_mensal += faturamento[i][j];

       }
       System.out.println("Faturamento de "+meses[i]+": "+faturamento_mensal);
       faturamento_mensal = 0;
   }

    System.out.println("Faturamento total: "+faturamento_total);
}
