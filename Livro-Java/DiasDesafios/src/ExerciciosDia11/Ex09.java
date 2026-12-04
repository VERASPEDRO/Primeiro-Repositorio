package ExerciciosDia11;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        //9. Crie um programa que leia um nome e apresente-o com a primeira letra maiúscula e o
        //restante em minúsculas.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o seu nome: ");
        String nome = entrada.nextLine();

        String resultado = nome.substring(0,1).toLowerCase() + nome.substring(1).toLowerCase();

        System.out.println(resultado);


        entrada.close();

    }
}
