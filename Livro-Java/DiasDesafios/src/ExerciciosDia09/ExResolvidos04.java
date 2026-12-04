package ExerciciosDia09;

import java.util.Scanner;

public class ExResolvidos04 {
    public static void main(String[] args) {
        //4) Crie um programa com um menu de banco que apresente a mensagem
        //correspondente à opção escolhida.
        Scanner entrada = new Scanner(System.in);
        System.out.println("1 - Depositar");
        System.out.println("2 - Sacar");
        System.out.println("3 - Consultar saldo");
        System.out.println("4 - Sair");
        System.out.print("Escolha uma opção: ");
        int opcao = Integer.parseInt(entrada.nextLine());
        switch (opcao){
            case 1 -> System.out.println("Abrindo a tela de deposito");
            case 2 -> System.out.println("Abrindo a tela de saque");
            case 3 -> System.out.println("Seu saldo e  R$ 1.250,00");
            case 4 -> System.out.println("Encerrando. Ate logo!");
            default -> System.out.println("Opcão invalida. ");

        }
        entrada.close();
    }
}
