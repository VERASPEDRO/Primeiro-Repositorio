package ExerciciosDia13;

import java.util.Scanner;

public class Ex05 {
    //05.Crie um programa que leia números até o usuário digitar “fim” e apresente o maior
    //deles.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String valor = entrada.nextLine();

        int maior = Integer.parseInt(valor);

       int numero ;

        while (!valor.equalsIgnoreCase("fim")) {

            numero = Integer.parseInt(valor);

            if (numero > maior) {
                maior = numero;
            }

            valor = entrada.nextLine();
        }

        System.out.println("Maior número: " + maior);
        entrada.close();
    }
}