package ExerciciosDia13;

import java.util.Scanner;

public class ExResolvidos05 {
    //5) Crie um menu que só encerra quando o usuário escolher a opção 0.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
         int opcao;
         do {
             System.out.println("""
                     =========================
                            MENU PRINCIPAL
                     =========================
                     1 - Consultar saldo
                     2 - Depositar
                     3 - Sacar
                     0 - Sair
                     =========================""");
             System.out.print("Escolha uma opção: ");

             opcao = Integer.parseInt(entrada.nextLine());

             switch (opcao) {
                 case 1 -> System.out.println("Seu saldo e R$ 1.250,00");
                 case 2 -> System.out.println("Abrindo a tela de deposito...");
                 case 3 -> System.out.println("Abrindo a tela de saque...");
                 case 0 -> System.out.println("Encerrando Até logo !");
                 default -> System.out.println("Opção invalida. ");

             }
             System.out.println();
         }while (opcao!= 0);

         entrada.close();

         }
    }
