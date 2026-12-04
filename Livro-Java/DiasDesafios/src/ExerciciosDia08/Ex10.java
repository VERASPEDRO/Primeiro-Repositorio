package ExerciciosDia08;

import javax.print.DocFlavor;
import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        //10. Crie um programa que leia o nome de um produto e a quantidade em estoque e
        //apresente um aviso quando o estoque estiver abaixo de 10.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o nome do produto");
        String produto = entrada.nextLine();

        System.out.println("Informe a QTD em estoque");
        double quantidade = Double.parseDouble(entrada.nextLine());

        if (quantidade >= 10 ){
            System.out.println("Tem produto em estoque");
        }else {
            System.out.println("AVISO: QTD ABAIXO DO ESTOQUE");
        }
entrada.close();
    }
}
