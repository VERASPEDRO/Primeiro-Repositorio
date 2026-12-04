package ExeerciciosDia10;

import java.util.Scanner;

public class Ex05 {
    //Crie um método calcularParcela que receba o valor total e o número de parcelas e
    //devolva o valor de cada parcela.
    static double calculaValorParcela (double valorTotal, double quatidadeParcelas){
        return valorTotal / quatidadeParcelas;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor total da compra: ");
        double valorCompra = sc.nextDouble();
        System.out.print("Digite a quantidade de parcelas: ");
        double qtdParcelas = sc.nextDouble();

        System.out.println("o valor de cada parcela sera: " + calculaValorParcela(valorCompra,qtdParcelas));
    }
}
