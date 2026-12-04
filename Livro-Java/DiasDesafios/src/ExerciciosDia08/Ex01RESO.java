package ExerciciosDia08;

import java.util.Scanner;

public class Ex01RESO {
    public static void main(String[] args) {
        //1) Crie um programa que leia um número e informe se ele é positivo, negativo ou zero.
        Scanner usuario = new Scanner(System.in);

        System.out.println("Digite um número");
        double numero = Double.parseDouble(usuario.nextLine());

        if (numero > 0) {
            System.out.println("positivo");
        }else if (numero < 0 ) {
            System.out.println("Negativo");
        }else {
            System.out.println("Zero");
        }
        usuario.close();
    }
}
