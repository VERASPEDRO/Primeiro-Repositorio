package ExerciciosDia05;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        /// 3. Crie um programa que leia o raio de um círculo e apresente a área (use Math.PI).
        Scanner entrada03 = new Scanner(System.in);
        System.out.printf("digite  o raio do circulo : ");
        double raio = Double.parseDouble(entrada03.nextLine());
        double areacirculo  = Math.PI * Math.pow (raio, 2);
        System.out.printf("A aerea do circulo e : " + areacirculo);
        entrada03.close();


    }
}
