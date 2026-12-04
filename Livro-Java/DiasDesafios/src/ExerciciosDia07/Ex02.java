package ExerciciosDia07;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {

        //2. Crie um programa que leia um nome e verifique se ele é igual a “admin” ignorando
        Scanner entrada = new Scanner(System.in);

        System.out.print("Qual o seu nome ? ");
        String nome = entrada.nextLine();

        boolean ehigualA = nome.equalsIgnoreCase("admin");
        System.out.print("O Resultado e " + ehigualA);
    }
}
