package ExerciciosDia11;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        //06. Crie um programa que leia um nome de usuário e valide se ele tem no mínimo 5
        //caracteres e não contém espaços

        Scanner entrada = new Scanner(System.in);

        System.out.println("Infome o nome do uauario: ");
        String nome = entrada.nextLine();


        /// nome tem 5 ou mais carat e não contem espaços.
        boolean nomeCerto = nome.length() >=5 && !nome.contains(" ");

        System.out.println(nomeCerto);

        entrada.close();
    }
}
