package ExeerciciosDia10;

import java.util.Scanner;

public class Ex04 {
    //04 Crie um método ehMaiorDeIdade que receba a idade e devolva um boolean, e use o
    //retorno dentro de um if no main.
    static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma idade por gentileza: ");
        int idade = sc.nextInt();

        if (ehMaiorDeIdade(idade)) {
            System.out.println( " voce e maior de idade");
        } else {
            System.out.println(" Voce e menor de idade");
        }
        sc.close();
    }
}