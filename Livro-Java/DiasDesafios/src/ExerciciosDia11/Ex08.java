package ExerciciosDia11;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        //08. Crie um programa que leia um texto e substitua todos os espaços por hífens.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe um texto: ");
        String texto = entrada.nextLine().replace(" ", "-");

        ///ou poderia criar uma nova variavel com o replace

        System.out.println(texto);

        entrada.close();


    }
}
