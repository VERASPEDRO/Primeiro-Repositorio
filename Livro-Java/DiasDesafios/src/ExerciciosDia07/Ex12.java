package ExerciciosDia07;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        //12. Crie um programa que leia um e-mail e apresente true se ele tiver mais de 5 caracteres
        //e não for igual a “teste”.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o seu e-mail:");
        String email = entrada.nextLine();

        boolean emailValido = email.length() > 5 && !email.equals("teste");

        System.out.println("E-mail válido? " + emailValido);

        entrada.close();
    }
}
