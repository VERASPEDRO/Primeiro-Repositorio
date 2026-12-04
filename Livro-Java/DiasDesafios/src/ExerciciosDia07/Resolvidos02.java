package ExerciciosDia07;

import java.util.Scanner;

public class Resolvidos02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o primeiro texto: ");
        String texto01 = entrada.nextLine();

        System.out.println("Digite o segundo texto: ");
        String texto02 = entrada.nextLine();

        System.out.println("comparando com equals: " + texto01.equals(texto02));
        System.out.println("comparando com ==:" + (texto01 == texto02));

        entrada.close();

    }
}
