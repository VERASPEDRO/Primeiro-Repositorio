package ExerciciosDia08;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        //13. Crie um programa que leia o valor da compra e a forma de pagamento (“dinheiro” ou
        //“cartão”) e aplique 5% de desconto apenas no dinheiro.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Qual foi o valor da compra ? ");
        double valorCompra = Double.parseDouble(entrada.nextLine());

        System.out.println("Qual a forma de pagamneto? DINHEIRO OU CARTÃO");
        String formaPagamento = entrada.nextLine();

        

    }
}
