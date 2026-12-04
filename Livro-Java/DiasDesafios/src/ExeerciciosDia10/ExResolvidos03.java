package ExeerciciosDia10;

import java.util.Scanner;

//3) Crie um método aplicarDesconto que receba o valor e o percentual e devolva o
//valor com desconto.
public class ExResolvidos03 {
    static double aplicarDesconto (double valor, double percentual){
        double desconto = valor *(percentual / 100);
        return valor -desconto;
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Digite o valor da compra");
        double valor = Double.parseDouble(sc.nextLine());

        System.out.println("Digite o percentual do desconto");
        double percentual = Double.parseDouble(sc.nextLine());

        double valorFinal = aplicarDesconto(valor,percentual);

        System.out.printf("Valor final : R$ %.2f%n", valorFinal);
        sc.close();
    }
    }

