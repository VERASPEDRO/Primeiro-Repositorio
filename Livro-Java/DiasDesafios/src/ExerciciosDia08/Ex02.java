package ExerciciosDia08;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        //2. Crie um programa que leia uma nota de 0 a 10 e informe “Aprovado” (7 ou mais),
        //“Recuperação” (5 ou mais) ou “Reprovado”.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma nota de 0 a 10");
        double nota = Double.parseDouble(entrada.nextLine());

        if (nota >=7){
            System.out.println("APROVADO");
        }else if (nota >= 5 ){
            System.out.println("RECUPERAÇÃO");
        }else
            System.out.println("REPROVADO");
        entrada.close();

    }
}
