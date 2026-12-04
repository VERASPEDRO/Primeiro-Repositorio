package ExerciciosDia11;

import java.util.Scanner;

public class ExResolvidos02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o seu Email: ");
        String email = entrada.nextLine().strip().toLowerCase();

        boolean valido = email.contains("@") && email.contains(".") && email.length() > 5;

        if (valido) {
            System.out.println("E mail válido.");
        } else
            System.out.println("E mail invalido.");

        entrada.close();
    }

}
