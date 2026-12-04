package ExerciciosDia09;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        //9. Crie um programa que leia a sigla de uma operação (“soma”, “sub”, “mult”, “div”) e dois
        //números, e apresente o resultado.
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma sigla de uma operação. soma”, “sub”, “mult”, “div");
        String sigla = entrada.nextLine().toLowerCase();

        System.out.println("Digite o primeiro numero; ");
        double numero01 = entrada.nextDouble();
        System.out.println("Digite o segundo numero; ");
        double numero02 = entrada.nextDouble();

        switch (sigla){
            case "soma"-> System.out.println(numero01 + numero02);
            case "sub" -> System.out.println(numero01 - numero02);
            case "mult" -> System.out.println(numero01 * numero02);

            case "div" -> {
                if (numero02 != 0) {
                    System.out.println(numero01 / numero02);
                } else {
                    System.out.println("não e possivel dividir por zero");
                }

            }
            default -> System.out.println("Sigla incorreta");
        }


    }
}
