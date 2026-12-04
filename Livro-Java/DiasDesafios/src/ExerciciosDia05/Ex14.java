package ExerciciosDia05;

import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        //        14. Crie um programa que leia o preço de um produto e a quantidade, calcule o subtotal

        Scanner entrada = new Scanner(System.in);
        System.out.println("Qual o preço do produto");
        double produto = entrada.nextDouble();
        System.out.println("Qual a quantidade de produtos");
        double qtdproduto = entrada.nextDouble();
        double subtotal = produto * qtdproduto ;
        System.out.printf("o subtotal e: R$ %.f2n%", subtotal);System.out.printf("O subtotal é: R$ %.2f%n", subtotal);
    }


}
