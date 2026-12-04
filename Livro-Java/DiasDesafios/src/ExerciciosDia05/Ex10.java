package ExerciciosDia05;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        //        10. Crie um programa que leia o salário de uma pessoa e apresente o valor com 15% de aumento.
        Scanner teclado = new Scanner(System.in);
        System.out.println("Qual e o seu salario ?");
        double salario = teclado.nextDouble();
        double aumento = salario * 0.15 ;
        double novoSalario = salario + aumento;
        System.out.println("o salario com aumento e " + novoSalario);
        teclado.close();



    }
}
