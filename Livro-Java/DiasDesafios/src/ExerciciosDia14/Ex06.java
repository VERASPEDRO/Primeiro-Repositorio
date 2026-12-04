package ExerciciosDia14;

public class Ex06 {
    //06.Crie um programa que apresente as tabuadas de 1 a 10 usando for aninhado.

    public static void main(String[] args) {

        for (int numeros = 1; numeros <= 10; numeros++) {

            System.out.println("Tabuada do " + numeros);

            for (int soma = 1; soma <= 10; soma++) {
                System.out.println(numeros + " x " + soma + " = " + (numeros * soma));
            }

            System.out.println();
        }


    }}