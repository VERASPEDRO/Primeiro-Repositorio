package ExerciciosDia13;

import java.util.Scanner;

public class ExResolvidos02 {
    //2) Crie um programa que apresente a tabuada de um número lido do teclado.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número:");
          int numero = Integer.parseInt(entrada.nextLine());

          int mutipliacador = 1;

          while (mutipliacador <=10) {
              System.out.println(numero + "x" + mutipliacador + " = " +
                      (numero * mutipliacador));
              mutipliacador++;
          }
          entrada.close();

    }
}
