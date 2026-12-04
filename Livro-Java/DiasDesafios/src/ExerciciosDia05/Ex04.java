package ExerciciosDia05;

import java.util.Scanner;


public class Ex04 {
    public static void main(String[] args) {
        ///   4. Crie um programa que leia três notas e apresente a média.
        Scanner entrada04 = new Scanner(System.in);
        System.out.println("Qual a primeira nota ?");
        double nota01 = Double.parseDouble(entrada04.nextLine());
        System.out.println("Qual a segunda nota ?");
        double nota02 = Double.parseDouble(entrada04.nextLine());
        System.out.println("Qual a terceira nota ?");
        double nota03 = Double.parseDouble(entrada04.nextLine());

        double media = (nota01 + nota02 +nota03 )/ 3 ;

        System.out.println(" A Media das 3 nota e : " + media);
        entrada04.close();
    }
}
