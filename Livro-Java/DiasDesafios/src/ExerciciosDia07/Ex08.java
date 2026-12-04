package ExerciciosDia07;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        //8. Crie um programa que leia a nota de um aluno e apresente true se ela estiver entre 0 e
        //10.


                Scanner entrada = new Scanner(System.in);

                System.out.print("Digite a nota do aluno : ");
                double nota = entrada.nextDouble();

                boolean notaValida = nota >= 0 && nota <= 10;

                System.out.println("A nota é válida? " + notaValida);

                entrada.close();
            }
        }
