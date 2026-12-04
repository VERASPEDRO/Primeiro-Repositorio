package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;


public class Ex05 {
    //05.Crie uma lista de nomes, remova o segundo elemento e apresente o resultado.
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("Pedro", "Lucas","João","Marcos"));
        nomes.remove(2);

        System.out.println(nomes);
    }
}






