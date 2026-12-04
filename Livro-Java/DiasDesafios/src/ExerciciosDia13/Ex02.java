package ExerciciosDia13;

public class Ex02 {
    public static void main(String[] args) {
        //2. Crie um programa que some os números de 1 a 100 e apresente o total.
        int soma = 0;
        int numero = 1;

        while (numero <=100) {
            soma += numero;
            System.out.println("Numero " + numero + "-" +  "Soma " + soma);

            numero++;
        }
    }
}