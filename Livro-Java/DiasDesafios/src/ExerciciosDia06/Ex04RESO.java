package ExerciciosDia06;

import java.util.Scanner;
//4) Crie um programa que leia dois números e troque os valores entre as duas
//variáveis.
public class Ex04RESO {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("digite o primeiro numero: ");
        int a  = Integer.parseInt(entrada.nextLine());

        System.out.print("Digite o segundo numero: ");
        int b = Integer.parseInt(entrada.nextLine());

        int auxiliar = a;
        a = b ;
        b = auxiliar;

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        entrada.close();

    }
}
