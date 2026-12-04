package ExerciciosDia08;

import java.util.Scanner;

public class Ex05RESO {
    public static void main(String[] args) {
        //5) Crie um programa que leia três números e apresente o maior deles.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o primeiro Numero");
        int a = Integer.parseInt(entrada.nextLine());

        System.out.println("Digite o segundo Numero");
        int b = Integer.parseInt(entrada.nextLine());

        System.out.println("Digite o terceiro Numero");
        int c = Integer.parseInt(entrada.nextLine());

        int maior = a;

        if (b > maior) {
            maior = b;
        }
        if (c > maior){ ;
            maior = c;
        }
        System.out.println("O maior e: " + maior);
entrada.close();
    }
}
