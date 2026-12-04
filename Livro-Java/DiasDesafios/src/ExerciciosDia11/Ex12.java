package ExerciciosDia11;

import java.util.Scanner;

public class Ex12 {
    //12. Crie um programa que leia um texto e apresente a primeira e a última letra.
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = entrada.nextLine();


        System.out.println("primeiraletra: " + texto.charAt(0));
        System.out.println("ultima letras: "+ texto.charAt(texto.length()-1));

        entrada.close();
    }
}
