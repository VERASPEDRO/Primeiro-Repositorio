package ExerciciosDia07;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        //11. Crie um programa que leia a idade e o peso de uma pessoa e apresente true se ela puder
        //doar sangue (entre 18 e 65 anos e no mínimo 50 kg).

        Scanner entrada = new Scanner(System.in);

        System.out.println("Qual a sua idade ? ");
        int idade = entrada.nextInt();
        System.out.println("Qual e o seu peso ?");
        double peso = entrada.nextDouble();

        boolean doarSangue = idade >= 18 && idade <=65 && peso >= 50;
        System.out.println(" a pessoa pode doar sangue ? " + doarSangue);

        entrada.close();
    }
}
