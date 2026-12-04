package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;

public class Ex02 {
    //2.Crie uma lista de preços e apresente a média.
    public static void main(String[] args) {
     List<Double>precos = new ArrayList<>(List.of(10.50,10.25,20.50));

     double soma = 0;

     for (Double preco : precos) {
         soma += preco;
     }
         double media = soma / precos.size();


        System.out.println(media );
    }
}
