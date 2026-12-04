package ExerciciosDia14;

public class Ex08 {
    //08.Crie um programa que desenhe um triângulo invertido de asteriscos com 5 linhas.

    public static void main(String[] args) {

        for (int linha = 5; linha >= 1; linha--) {
            for (int coluna = 1; coluna <= linha; coluna++) {

                System.out.print("*");
            }
            System.out.println();
        }
    }
}