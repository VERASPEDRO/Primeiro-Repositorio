package ExerciciosDia06;

import java.util.Scanner;

public class Ex03RESO {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o preço do produto : ");
        double preco = Double.parseDouble(entrada.nextLine());

        preco*=1.15;

        System.out.printf("Preço com aumento : R$ %.2f%n", preco);
        entrada.close();
    }
}
