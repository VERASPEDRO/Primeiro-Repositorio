package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex04 {
    //4.0Crie uma lista de números e apresente apenas os pares.
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);


        System.out.println("Digite quatro números:");
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());
        numeros.add(entrada.nextInt());

        for (Integer numero:numeros){
            if (numero %2 == 0 ){
                System.out.println(numero);
                entrada.close();
            }
        }






    }
}
