package ExerciciosDia06;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        //3. Crie um programa que leia o valor de uma compra, some 9.90 de frete usando += e
        //apresente o total.
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite qual foi o valor da compra ? ");
        double valorCompra = entrada.nextDouble();

         valorCompra += 9.90;

        System.out.printf("O valor da compra com o frete fica : R$ %.2f%n " , valorCompra);

        entrada.close();

    }
}
