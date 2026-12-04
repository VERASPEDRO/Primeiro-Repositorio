package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex12 {
    //12.Crie uma lista de nomes e apresente apenas os que começam com a letra “A”.
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(

                List.of("Pedro" , "João" ,"Lucas","Andre"));
        System.out.println( "Lista Antiga de Alunos: ");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        System.out.println("Adicione mais tres nomes a Lista: ");
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i <3 ; i++){
        nomes.add(entrada.nextLine());
    }
        System.out.println("Lista Atualizada: ");
        for (String nome :nomes) {
            System.out.println(nome);

        }
        System.out.println("Alunos que começan com a letra 'A'");
        for (String nome : nomes){
            if (nome.startsWith("A")){
                System.out.println(nome);
            }
        }
}
}
