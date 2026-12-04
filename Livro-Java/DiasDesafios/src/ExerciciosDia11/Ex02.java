package ExerciciosDia11;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        //02. Crie um programa que leia um texto e apresente a quantidade de caracteres.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe um texto");
        String texto = entrada.nextLine();

        System.out.println("Quantidade de caracteres" + texto.length());

        entrada.close();
    }
}
