package ExerciciosDia11;

import java.util.Scanner;

public class Ex11 {
    //11. Crie um programa que leia duas palavras e informe se a primeira contém a segunda.
    public static void main(String[] args) {
        Scanner entranda = new Scanner(System.in);

        System.out.print("Digite uma palavra ");
        String primeira = (entranda.nextLine());


        System.out.print("Digite outra ");
        String segunda = (entranda.nextLine());

       boolean resultado = primeira.contains(segunda);
        System.out.println("A primeira palavra contém a segunda? "+ resultado);

    }
}
