package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex07 {
    //07.Crie uma lista de números e conte quantos são maiores que 10.
    public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in);

    List<Integer> numeros = new ArrayList<>();

        System.out.println("Digite uma sequencia de 6 numeros; ");

        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());


        int contador = 0;

        for (Integer numero : numeros){

            if (numero > 10)
                contador ++;

        }
        System.out.println("Quantidade de números maiores que 10: " + contador);

        entrada.close();

    }

}
