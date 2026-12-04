package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex03 {
    //Crie uma lista de nomes e verifique se um nome digitado pelo usuário existe nela.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        List<String> nomes = new ArrayList<>(
                List.of("pedro","veras","joão","silva"));

        System.out.println("Digite um nome");
        String nomeDigitado = entrada.nextLine();

        System.out.println("contem o mesmo nome ? " + nomes.contains(nomeDigitado));




    }
}
