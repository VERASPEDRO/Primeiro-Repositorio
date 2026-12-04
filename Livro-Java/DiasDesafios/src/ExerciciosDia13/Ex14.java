package ExerciciosDia13;

import java.util.Scanner;

public class Ex14 {
    //Crie um programa que sorteie um número de 1 a 100 com Math.random() e peça ao
    //usuário que adivinhe, informando “maior” ou “menor” a cada tentativa.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numeroSorteado = (int) (Math.random() * 100) + 1;
        int palpite = entrada.nextInt();

        while (numeroSorteado != palpite) {
            if (numeroSorteado > palpite)
                System.out.println("o numero sorteado e maior");
            else if (numeroSorteado < palpite) {
                System.out.println("o numero sorteado e menor");
            }

            palpite = entrada.nextInt();

        }
        System.out.println("Parabéns! Você acertou!");

        entrada.close();
        }

    }


