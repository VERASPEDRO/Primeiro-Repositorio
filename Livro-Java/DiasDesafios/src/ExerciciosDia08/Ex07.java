package ExerciciosDia08;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        //7. Crie um programa que leia três lados e informe se eles formam um triângulo (cada lado
        //deve ser menor que a soma dos outros dois)
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro lado");
        int lado01 = Integer.parseInt(sc.next());

        System.out.println("Digite o primeiro lado");
        int lado02 = Integer.parseInt(sc.next());

        System.out.println("Digite o primeiro lado");
        int lado03 = Integer.parseInt(sc.next());

if (lado01 < lado02 + lado03 && lado02 < lado01 + lado03 && lado03 < lado01 + lado02) {
    System.out.println("Forma um triangulo");
}else {
    System.out.println("Não forma um triangulo");
}

sc.close();
    }
}
