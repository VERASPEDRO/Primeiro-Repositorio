package ExerciciosDia14;

public class ExResolvidos02 {
    //2) Crie um programa que desenhe um triângulo de asteriscos com 5 linhas.
    public static void main(String[] args) {
        for (int linha = 1; linha <= 5; linha++) {
            for (int coluna = 1; coluna <= linha; coluna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}