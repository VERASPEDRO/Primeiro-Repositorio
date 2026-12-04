package ExerciciosDia11;

import java.util.Scanner;

public class ExResolvidos01 {
    public static void main(String[] args) {
//1) Crie um programa que leia um nome completo e apresente apenas o primeiro nome.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o seu nome completo: ");
        String nomeCompleto = entrada.nextLine().strip();

        String primeiroNome = nomeCompleto.split(" ")[0];

        System.out.println("Primeiro nome: " + primeiroNome);

        entrada.close();

    }
}
