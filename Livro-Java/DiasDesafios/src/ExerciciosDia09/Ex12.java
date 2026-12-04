package ExerciciosDia09;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        //12. Crie um programa de menu de uma lanchonete com cinco opções, apresentando o preço
        //do item escolhido.
        Scanner entrada = new Scanner(System.in);
        System.out.println("MENU");
        System.out.println("1-coca Cola");
        System.out.println("2-hamburgue");
        System.out.println("3-batata Frita");
        System.out.println("4-milk shake");
        System.out.println("5-combo completo");
        System.out.println("Digite a Sua Escolha");

        int menu = Integer.parseInt(entrada.nextLine());


        switch (menu) {
            case 1 -> System.out.println("Coca Cola: 20 R$");
            case 2 -> System.out.println("Hamburgue: 10 R$");
            case 3 -> System.out.println("Batata Frita: 15 R$");
            case 4 -> System.out.println("Milk Shake 50 R$");
            case 5-> System.out.println("Combo Completo: 25 R$");

            default -> System.out.println("Escolha errada");
        }


    }
}