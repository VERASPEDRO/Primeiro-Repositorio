package ExerciciosDia09;

import java.util.Scanner;

public class ExResolvidos02 {
    public static void main(String[] args) {
        //2) Crie um programa que leia uma letra e informe se ela é vogal ou consoante.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma letra :");
        String letra  =  entrada.nextLine().strip().toLowerCase();

        switch (letra) {
            case "a", "e", "i", "o", "u" -> System.out.println("Vogal");
            default -> System.out.println("Consoante");
        }
            entrada.close();

    }
}
