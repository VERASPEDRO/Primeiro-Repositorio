package ExerciciosDia08;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        //9. Crie um programa que leia dois números e apresente qual é o menor, tratando também o
        //caso de igualdade.
        Scanner use = new Scanner(System.in);

        System.out.println("Informe o primeiro numero: ");
        double number01 = Double.parseDouble(use.nextLine());

        System.out.println("informe o degundo numero: ");
        double  number02 = Double.parseDouble(use.nextLine());

<<<<<<< HEAD
        if (number01 < number02){
            System.out.println("o menor numero e Numero " + number01);
        } else if (number02 <number01) {
            System.out.println("O menor numero e o numero " + number02);
        }else {
            System.out.println("os numero são iguais");
=======
        if (number01 < number02) {
            System.out.println("O menor numero e o numero: " + number01);
        } else if (number02 < number01) {
            System.out.println("o menor numero e o numero: " + number02);
        }else {
            System.out.println("Os numero são iguais");
>>>>>>> origin/DEV

        }
        use.close();

    }
}
