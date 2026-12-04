package ExerciciosDia13;

import java.util.Scanner;

public class Ex06 {
    //Crie um programa que leia uma idade e repita a pergunta enquanto o valor informado
    //for negativo.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        int idade = -1;

        while (idade < 0) {
            System.out.println("Digite a sua idade");
            idade = entrada.nextInt();

        }
        System.out.println(idade);

        entrada.close();


    }
}
