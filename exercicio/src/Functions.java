public class Functions {
    public static int fatorial(int n){
        if (n == 1){
            return 1;
        }

        return n * fatorial(n-1);
    }

    public static int aprovacao(String[] gabarito, String[] provaAluno){
        int nota = 0;

        for (int i = 0; i < gabarito.length; i++){
            for (int j = 0; j < provaAluno.length; j++){
                if (gabarito[i].equals(provaAluno[j]) && j == i){
                    nota++;
                }
            }
        }

        return nota;
    }
}
