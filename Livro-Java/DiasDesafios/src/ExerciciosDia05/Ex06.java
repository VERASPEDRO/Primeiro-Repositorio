package ExerciciosDia05;

import java.util.Scanner;

public class Ex06 {

        public static void main(String[] args) {
            //6. Crie um programa que leia o valor de uma compra e o número de parcelas e apresente o valor de cada parcela.
            Scanner entrada005 = new Scanner(System.in);
            System.out.println("Qual o valor da compra ? ");
            double valorCompra = entrada005.nextDouble();
            System.out.println("Quantas parcela");
            int qtdParcela = entrada005.nextInt();
            double valorParcela = valorCompra / qtdParcela ;
            System.out.println("o Valor das parcelas e " + valorParcela);

        }
}
