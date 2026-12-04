package ExerciciosDia13;

import java.util.Scanner;

public class ExResolvidos04 {
    //04. Crie um programa que leia um número e apresente o fatorial dele.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int numero = Integer.parseInt(entrada.nextLine());

        long fatorial = 1;
        int contador = numero;

        while (contador > 1){
            fatorial *= contador;
            contador--;
        }
        System.out.println(numero + "! = " + fatorial);

        entrada.close();
    }
}
