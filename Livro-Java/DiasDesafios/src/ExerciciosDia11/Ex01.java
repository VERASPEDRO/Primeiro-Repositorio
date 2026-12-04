package ExerciciosDia11;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        //01. Crie um programa que leia um nome e apresente-o em maiúsculas e em minúsculas.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um texto ");
        String texto = entrada.nextLine();

        System.out.println("Maiscula" + texto.toUpperCase());
        System.out.println("Minuscula" + texto.toLowerCase());



        entrada.close();
    }
}













