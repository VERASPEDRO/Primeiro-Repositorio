package ExerciciosDia07;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        //7. Crie um programa que leia uma idade e apresente true se a pessoa NÃO for maior de
        //idade, usando o operador !
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a sua idade : ");
        int idade = entrada.nextInt();

        /// outra alternativa System.out.println(!(idade >=18));
        boolean maiorDeIdade = idade >= 18;
        System.out.println("maior de idade: " + !maiorDeIdade);
        entrada.close();


    }
}
