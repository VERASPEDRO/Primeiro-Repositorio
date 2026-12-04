package ExerciciosDia13;

import java.util.Scanner;

public class Ex11 {
    //11.Crie um programa que leia um número e apresente quantos dígitos ele tem (dica: divida
    //por 10 até chegar a zero).
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero;
        int contador = 0;

        numero = entrada.nextInt();

        while (numero != 0 ){
            numero = numero / 10;
            contador ++;
        }
        System.out.println("Quantidade de dígitos: " + contador);
    }
}
