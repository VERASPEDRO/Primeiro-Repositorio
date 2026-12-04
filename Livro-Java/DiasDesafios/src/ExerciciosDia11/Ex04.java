package ExerciciosDia11;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        //04. Crie um programa que leia uma frase e conte quantas palavras ela tem.
        Scanner entrada  = new Scanner(System.in);

        System.out.println("Infome uma frase: ");
        String frase = entrada.nextLine().strip();

        String [] partes = frase.split("\\s+");

        System.out.println("A quantidade de palavras e: " + partes.length);

        entrada.close();

    }
}
