package ExerciciosDia08;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        //8. Crie um programa que leia a temperatura e apresente “Frio” (abaixo de 15), “Ameno” (de
        //15 a 25) ou “Quente” (acima de 25).
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a temperatura atual");
        double temperatura = Double.parseDouble(sc.nextLine());

        if (temperatura <= 15) {
            System.out.println("Frio");
        } else if (temperatura <= 25) {
            System.out.println("Ameno");
        }else{
            System.out.println("Quente");
        }
sc.close();
    }
}
