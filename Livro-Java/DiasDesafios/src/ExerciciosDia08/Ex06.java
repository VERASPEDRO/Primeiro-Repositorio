package ExerciciosDia08;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        //6. Crie um programa que leia o salário de uma pessoa e calcule o imposto: isento até 2000,
        //10% até 5000 e 20% acima disso.

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o seu salario");
        double salario = sc.nextDouble();

        double imposto = 0;

        if (salario <= 2000) {
            imposto = 0;
        } else if (salario <=5000) {
            imposto = salario * 0.10;
        }else {
            imposto = salario * 0.20;
        }
            System.out.println("Salario R$: " + salario);
            System.out.println("imposto R$: " + imposto);


        sc.close();
    }
}
