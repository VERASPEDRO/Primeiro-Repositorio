package ExerciciosDia11;

import java.util.Scanner;

public class ExResolvidos05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String palavra = entrada.nextLine().strip().toLowerCase();

        String invertida = new StringBuilder(palavra).reverse().toString();

        if (palavra.equals(invertida)){
            System.out.println("É um palíndromo!");
        }else {
            System.out.println("Não e um palíndromo. ");
        }
        entrada.close();
    }
}
