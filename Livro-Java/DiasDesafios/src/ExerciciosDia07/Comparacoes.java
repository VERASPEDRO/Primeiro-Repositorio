package ExerciciosDia07;

import java.util.Scanner;

public class Comparacoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o seu nome:");
        String nome = scanner.nextLine();
// 1
        System.out.println("Digite a sua idade:");
        int idade = Integer.parseInt(scanner.nextLine());
        System.out.println("Digite o seu saldo:");
        double saldo = Double.parseDouble(scanner.nextLine());
        boolean maiorDeIdade = idade >= 18;
// 2
        boolean temSaldo = saldo > 0;
// 3
        boolean aprovado = maiorDeIdade && temSaldo;
// 4
        boolean ehAdministrador = nome.equalsIgnoreCase("admin"); // 5
        System.out.println("Maior de idade: " + maiorDeIdade);
        System.out.println("Tem saldo: " + temSaldo);
        System.out.println("Aprovado: " + aprovado);System.out.println("É administrador: " + ehAdministrador);
        System.out.println("Não aprovado: " + !aprovado);
// 6
        scanner.close();

    }
}
