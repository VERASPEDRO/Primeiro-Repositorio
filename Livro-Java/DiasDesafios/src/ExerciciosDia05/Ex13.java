package ExerciciosDia05;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        //        13. Crie um programa que leia a quantidade de segundos e apresente quantos minutos e quantos segundos restantes isso representa (dica: use / e %).
    Scanner entrada = new Scanner(System.in);
        System.out.println("Quantos segundo se passou ? ");
        int segundos = entrada.nextInt();
        int minutos = segundos / 60 ;
        int segundosrestante = segundos % 60 ;
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos restantes: " + segundosrestante);

    }


}
