package ExerciciosDia08;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        //4. Crie um programa que leia a idade e o peso de uma pessoa e informe se ela pode doar
        //sangue.
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a sua idade, Por Gentileza: ");
        var idade = Integer.parseInt(sc.nextLine());

        System.out.println("Informe também o seu Peso:");
        var peso = Double.parseDouble(sc.nextLine());

        boolean doarSangue = idade >=27 && peso >= 60 ;

        if (idade >=27 && peso >=60) {
            System.out.println("Pode Doar");
        }else{
            System.out.println("Não pode doar !");}
        System.out.println(doarSangue);

        sc.close();
    }

}
