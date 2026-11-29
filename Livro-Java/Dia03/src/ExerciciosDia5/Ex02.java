package ExerciciosDia5;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner entrada01 = new Scanner(System.in);
        System.out.printf("Qual e a base : ");
        double base = Double.parseDouble(entrada01.nextLine());
        System.out.printf("Qual e a altura");
        double altura = Double.parseDouble(entrada01.nextLine());
        double area = altura * base ;
        System.out.println("A aerea do retangulo e: " + area);

        entrada01. close();
    }
}
