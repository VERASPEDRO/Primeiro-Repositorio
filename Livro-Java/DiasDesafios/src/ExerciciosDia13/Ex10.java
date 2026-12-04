package ExerciciosDia13;

import java.util.Scanner;

public class Ex10 {
    // 10. Crie um programa que simule um caixa: leia preços até o usuário digitar 0 e apresente o
    //total da compra e a quantidade de itens.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double soma = 0;
        int contador = 0;
        double preco = 0;

        preco = entrada.nextDouble();

        while (preco  != 0){
            soma += preco;
            contador ++;
            preco = entrada.nextDouble();

        }
        System.out.println("Total da compra: R$ " + soma);
        System.out.println("Quantidade de Itens " + contador);

        entrada.close();
    }



}
