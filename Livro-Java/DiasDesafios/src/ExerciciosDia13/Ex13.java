package ExerciciosDia13;

import java.util.Scanner;

public class Ex13 {
//Crie um menu com quatro opções que só encerra na opção 0, usando do/while e
//switch.
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    String menu = """
            =====================
                  MENU
            -1 HAMBURGUER:
            -2 BATATA FRITA:
            -3 CACHORRO QUENTE:
            -4 COCA COLA:
            -0 SAIR :
            =====================
            """;

    int opcao;

    do {
        opcao = entrada.nextInt();

        switch (opcao) {
            case 1 -> System.out.println("Hamburguer");
            case 2 -> System.out.println("Batata Frita");
            case 3 -> System.out.println("Cachorro Quente");
            case 4 -> System.out.println("Coca Cola");
            case 0 -> System.out.println("Pedido finalizado");
            default -> System.out.println("Número incorreto");
        }

    } while (opcao != 0);

        }

        }



