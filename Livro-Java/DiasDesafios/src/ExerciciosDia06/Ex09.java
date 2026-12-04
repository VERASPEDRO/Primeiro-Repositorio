package ExerciciosDia06;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        //9. Crie um programa que leia um número e apresente o dobro dele usando *=.
        Scanner usuario = new Scanner(System.in);
        System.out.println("Digite um numero : ");
        int numero =  Integer.parseInt(usuario.nextLine());

        numero *= 2;

        System.out.println("O dobro do numero e " + numero);

    }
}
