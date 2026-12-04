package ExerciciosDia13;

import java.util.Scanner;

public class Ex09 {
    //09 . Crie um programa que leia notas até o usuário digitar -1 e apresente a média das notas
    //válidas.
    public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in);

    double notas = 0;
    int contador = 0;
    double soma = 0;

    System.out.println("Digite uma nota oiu -1 para finalizar: ");
    notas =entrada.nextDouble();

   while (notas != -1){

       soma += notas ;
       contador ++;

       System.out.println("Digite uma nota oiu -1 para finalizar: ");
       notas = entrada.nextDouble();
    }
        if (contador > 0 ){
            double media = soma /contador;
            System.out.println("Média das notas: %2.f%n " + media);
        } else {
            System.out.println("Nenhuma nota foi informada.");
        }
        entrada .close();
    }

}
