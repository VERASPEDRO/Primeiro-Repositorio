package ExercicosDia12;

import java.util.List;
//4) Crie uma lista de nomes e apresente todos em uma única linha, separados por
//vírgula.
public class ExResolvidos04 {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bruno", "Carla");

        System.out.println(String.join(",", nomes));
    }
}
