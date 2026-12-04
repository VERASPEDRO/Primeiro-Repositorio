package ExerciciosDia14;

public class ExReolvidos04 {
    //4) Crie um programa que apresente os 10 primeiros números da sequência de
    //Fibonacci.
    public static void main(String[] args) {
        int anterior = 0;
        int atual = 1;

        for (int i = 1; i <= 10; i++) {
            System.out.print(anterior + " ");
            int proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }
        System.out.println();
    }
}