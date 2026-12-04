package ExerciciosDia11;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        //10. Crie um programa que leia um telefone com máscara e apresente apenas os dígitos.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o seu numero de telefone: ");
        String numero = entrada.nextLine()
                .replace("(","")
                .replace(")", "")

                .replace(" ", "");


        System.out.println(numero);
    }
}
