package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;

public class Ex06 {
    //06.Crie duas listas e apresente uma terceira contendo os elementos das duas.
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("Pedro", "Jõao", "Marcos", "Lucas"));

        List<String> nomes2 = new ArrayList<>(List.of("Kelly", "Kallyne", "Ketllyn", "Kemmilly"));

        List<String> nomes3 = new ArrayList<>();
        nomes3.addAll(nomes);
        nomes3.addAll(nomes2);

        int contador = 1;

        for (String nome : nomes3){
            System.out.println(contador + " - " +nome);
            contador ++;

        }


    }
}
