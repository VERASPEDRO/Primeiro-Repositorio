package ExercicosDia12;

import java.util.List;
//2) Crie uma lista de números e apresente a soma de todos.
public class ExResolvidos02 {
    public static void main(String[] args) {
        List <Integer> numeros = List.of (10,25,3,47,8);

        int soma = 0;

        for (int numero : numeros) {
             soma += numero;

        }
        System.out.println("soma:" + soma);
    }
}
