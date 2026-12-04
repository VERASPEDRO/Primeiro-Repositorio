package ExercicosDia12;

import java.util.List;

public class Ex13 {
    //13.Crie um array de 5 posições, preencha com números e apresente a soma.
    public static void main(String[] args) {
     double [] numeros =  new double [5];
     numeros[1] = 10;
     numeros[2] = 5;
     numeros[3] = 15;
     numeros[4] = 34;

     double soma = 0;

     for (Double numero : numeros) {
         soma += numero;

     }
        System.out.println(soma);
    }
}