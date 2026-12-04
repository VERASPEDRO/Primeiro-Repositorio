package ExerciciosDia09;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
       // 5. Crie um programa que leia uma nota de A a E e apresente a faixa de pontuação
       // correspondente.
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a nota do aluno de (A a E)");
        String nota = entrada.nextLine().strip().toUpperCase();

        switch (nota){
            case "A" -> System.out.println("Nota 10 ");
            case "B" -> System.out.println("Nota 9 ");
            case "C" -> System.out.println("Nota 8 ");
            case "D" -> System.out.println("Nota 7");
            case "E" -> System.out.println("Nota 6");
            default -> System.out.println("Numero incorreto");
        }
    }
}
