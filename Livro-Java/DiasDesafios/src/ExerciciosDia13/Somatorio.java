package ExerciciosDia13;

import java.util.Scanner;

public class Somatorio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double soma = 0;
        int quantidade = 0;
        boolean continuar = true;

        while (continuar) {
            System.out.println("Digite um número ou 'fim' para encerrar: ");
            String entrada = scanner.nextLine().strip();

            if (entrada.equalsIgnoreCase("Fim")) {
                continuar = false;

            } else {
                soma += Double.parseDouble(entrada);
                quantidade++;
            }
        }
        System.out.println("Quantidade de números: " + quantidade);
        System.out.printf("soma %.2f%n", soma);

        if (quantidade > 0){
            System.out.printf("Media: %.2f%n", soma / quantidade);
        }
    }
}