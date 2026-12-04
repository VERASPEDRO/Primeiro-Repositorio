package ExerciciosDia14;

import java.util.Scanner;

public class Ex13 {
    //13-Crie um programa que leia uma frase e conte quantas vogais ela tem.
    public static void main(String[] args) {

        Scanner entrada =  new Scanner(System.in);
            String frases = entrada.nextLine();

            int contadorVogais = 0;

            for (int i = 0; i < frases.length(); i++) {

                char letra = Character.toUpperCase(frases.charAt(i));

                if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
                    System.out.println("vogal ");

                    contadorVogais++;
                }
            }
              System.out.println("Quantidade de vogais: " + contadorVogais);
            }
    }

