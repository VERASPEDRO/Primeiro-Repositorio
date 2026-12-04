package ExerciciosDia09;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        //7. Crie um programa que leia a inicial de um sexo (“M” ou “F”) e apresente uma mensagem
        //personalizada.

        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe 'F' se for mulher informe 'M' se for homem");
        String inicial = entrada.next().toUpperCase();

        switch (inicial){
            case "M" -> System.out.println("Bom dia Senhor ! ");
            case "F" -> System.out.println("Bom dia Senhora !");
            default -> System.out.println("Letra incorreta");
        }


    }
}
