package ExerciciosDia08;

import javax.print.DocFlavor;
import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        //10. Crie um programa que leia o nome de um produto e a quantidade em estoque e
        //apresente um aviso quando o estoque estiver abaixo de 10.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o nome do pedido");
        String produto = entrada.nextLine();

        System.out.println("Infome a QTD de produtos");
        int quantidade = Integer.parseInt(entrada.nextLine());

        if (quantidade > 10) {
            System.out.println("tem " + quantidade + " unidades Em estoque ");
        }else {
            System.out.println("AVISO: estoque abaixo de 10 UND");
        }

    }
}
