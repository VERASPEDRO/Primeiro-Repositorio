package ExerciciosDia06;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        //6. Crie um programa que leia um salário e aplique dois aumentos consecutivos de 10%,
        //apresentando o valor final.
        Scanner teclado = new Scanner(System.in);
        System.out.print("Dgite seu salario ? ");
        double salario = teclado.nextDouble();

        salario *= 1.10;
        salario *= 1.10;

        System.out.printf("O valor final do seu salario e : R$ %.2f%n" , salario);

        teclado.close();
    }
}
