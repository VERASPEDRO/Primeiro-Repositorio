package ExerciciosDia14;

import java.util.ArrayList;
import java.util.List;

public class Ex09 {
    //09.Crie um programa que percorra uma lista de preços aplicando 10% de desconto em cada
    //um e apresentando o antes e o depois.
    public static void main(String[] args) {
            ArrayList<Double> precos = new ArrayList<>(List.of(100.50 ,20.20, 300.50,40.25, 50.50));

            for (int i  = 0; i < precos.size(); i++) {
                double desconto = precos.get(i) * 0.10;
                double precoOriginal = precos.get(i);
                double precoFinal = precoOriginal - desconto;

                System.out.printf("Preço Original: R$ %.2f%n", precoOriginal);
                System.out.printf("Desconto: R$ %.2f%n", desconto);
                System.out.printf("Preço Final: R$ %.2f%n", precoFinal);
                System.out.println("------------------------");

            }


    }
}
