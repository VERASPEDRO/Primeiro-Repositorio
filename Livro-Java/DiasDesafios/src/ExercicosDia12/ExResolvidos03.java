package ExercicosDia12;

import java.util.List;
//3) Crie uma lista de números e apresente o maior e o menor.
public class ExResolvidos03 {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(10,25,347,8);

        int maior = numeros.get(0);
        int menor = numeros.get(0);

        for (int numero : numeros){
            if (numero > maior){
                maior = numero;
            }
            if (numero < menor){
                menor = numero;
            }
        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}
