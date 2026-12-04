package ExerciciosDia11;

import java.util.Scanner;

public class ExResolvidos03 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um texto");
        String texto = entrada.nextLine();

        String invertido = new StringBuilder(texto).reverse().toString();
        System.out.println("Invertido: " + invertido);

        entrada.close();
    }
}
