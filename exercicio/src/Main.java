import java.util.Scanner;

void main() {

    Scanner entrada = new Scanner(System.in);

    String sexo;
    String corOlhos;
    String corCabelo;
    int idade;
    int[] idades = new int[20];
    int menorIdade;
    int maiorIdade;
    int contGrupoSeleto = 0;
    int contIdade = 0;

    System.out.print("Digite sua idade: ");
    idade = entrada.nextInt();
    if (idade !=-1){
        idades[0] = idade;
    }

    while (idade != -1){
        System.out.print("Qual o seu sexo? (masculino ou feminino): ");
        sexo = entrada.next();

        System.out.print("Qual a cor dos seus olhos? (azul, verde ou castanho): ");
        corOlhos = entrada.next();

        System.out.print("Qual a cor do seu cabelo? (loiro, castanho ou preto): ");
        corCabelo = entrada.next();

        if (sexo.equals("feminino") && idade >= 18 && idade <= 35 && corOlhos.equals("verde") && corCabelo.equals("loiro")){
            contGrupoSeleto++;
        }

        System.out.print("Digite sua idade: ");
        idade = entrada.nextInt();
        if (idade !=-1){
            contIdade++;
            idades[contIdade] = idade;
        }

    }

    maiorIdade = idades[0];
    menorIdade = idades[0];

    for (int i = 0; i < contIdade; i++){
        if (idades[i] > maiorIdade){
            maiorIdade = idades[i];
        } else {
            if (idades[i] < menorIdade){
                menorIdade = idades[i];
            }
        }
    }

    System.out.println("\n ------ RESUMO ------");
    System.out.println("Maior idade: "+ maiorIdade);
    System.out.println("Menor idade: "+ menorIdade);
    System.out.println("Indivíduos do sexo feminino cuja idade está entre 18 e 35 anos \n" +
            "e que possuem olhos verdes e cabelos louros: "+ contGrupoSeleto);
}
