package ExerciciosDia08;

import java.util.Scanner;

public class Ex04RESO {
    public static void main(String[] args) {
        //4) Crie um programa que leia o valor de uma compra e aplique 10% de desconto acima
        //de 500, ou 5% acima de 200.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o valor da compra");
        double valor = Double.parseDouble(entrada.nextLine());

        double desconto;

        if (valor > 500) {
            desconto = valor * 0.10;
        } else if (valor > 200 ) {
            desconto = valor * 0.05;
        } else {
            desconto=0;
            }
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Total : R$ %.2f%n", valor - desconto);

        entrada.close();
        }
    }

