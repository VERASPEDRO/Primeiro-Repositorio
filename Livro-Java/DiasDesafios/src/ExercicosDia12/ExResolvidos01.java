package ExercicosDia12;

import java.util.List;
//1) Crie uma lista com 5 nomes e apresente todos.
public class ExResolvidos01 {
    public static void main(String[] args) {
        List<String>nomes = List.of("Ana", "Bruno", "Carla","Diego","Elisa");
        for (String nome :nomes){
            System.out.println(nome);
        }
    }
}
