package ExerciciosDia14;

import java.util.Scanner;

public class Ex11 {
    //11.Crie um programa que leia um número e apresente todos os seus divisores.
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);

        int numero = entrada.nextInt();

        for (int i = 1; i <= numero ; i++){
            if (numero % i == 0){
                System.out.println(i);
            }

            }
        }
    }