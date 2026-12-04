package ExerciciosDia05;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        ///2.Crie um programa que leia a base e a altura de um retângulo e apresente a área.
        Scanner entrada01 = new Scanner(System.in);

        System.out.println("Qual a base do retângulo?");
        double base = Double.parseDouble(entrada01.nextLine());

        System.out.println("Qual a altura do retângulo?");
        double altura = Double.parseDouble(entrada01.nextLine());

        double area = base * altura;

        System.out.println("A área do retângulo é: %.2f" + area);

        entrada01.close();
    }
}


