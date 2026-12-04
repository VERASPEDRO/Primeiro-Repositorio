package ExerciciosDia07;

import java.util.Scanner;

public class Resolvidos03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = Integer.parseInt(teclado.next());

        System.out.print("Digite o saldo: ");
        double saldo =  teclado.nextDouble();

        boolean aprovado = idade >= 18 && saldo > 1000;

        System.out.print("Aprovado: " + aprovado);

        teclado.close();

    }
}
