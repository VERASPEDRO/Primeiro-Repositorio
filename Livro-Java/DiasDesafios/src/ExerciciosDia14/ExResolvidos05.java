package ExerciciosDia14;

import java.util.Scanner;

public class ExResolvidos05 {
    //5) Crie um programa que leia uma palavra e apresente cada letra em uma linha.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma palavra");
        String palavra = entrada.nextLine().strip();

        for (int i = 0; i < palavra.length(); i++){
            System.out.println((i + 1) + ": " + palavra.charAt(i));
        }
        entrada.close();
    }
}
