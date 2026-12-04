package ExerciciosDia14;

import java.util.ArrayList;
import java.util.List;

public class Ex05 {
    //05.Crie um programa que percorra uma lista de nomes apresentando cada um com a
    //posição ao lado.
    public static void main(String[] args) {
        ArrayList<String> nome = new ArrayList<>(List.of("Pedro" , "Lucas" , "André" , "kelly"));
        for (String nomes :nome ) {
            System.out.println(nomes);

        }

    }
}
