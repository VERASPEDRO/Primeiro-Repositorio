package ExerciciosDia08;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        //01- Crie um programa que leia a idade e informe se a pessoa pode votar (16 anos ou mais).
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a sua idade: ");
        int idade = entrada.nextInt();

        if (idade >= 16) {
            System.out.println("Voçê pode votar. ");
        }else System.out.println("Voçê não pode votar");

        entrada.close();
        }

    }

