package ExeerciciosDia10;

import java.util.Scanner;

public class Ex14 {
    //14 . Crie um método calcularCustoViagem que receba distância, consumo do carro e
    //preço do combustível e devolva o custo total.
    static double calcularCustoViagem (double distancia, double consumo, double precoCombustivel){
        return ((distancia / consumo) * precoCombustivel);

    }
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe a distancia percorrida: ");
        double distancia = Double.parseDouble(entrada.nextLine());

        System.out.print("Informe o consumo do seu carro: ");
        double consumo = Double.parseDouble(entrada.nextLine());

        System.out.print("Informe o preço do combostivel: ");
        double precoCombustivel = Double.parseDouble(entrada.nextLine());

        if (consumo <=0){
            System.out.println("Consumo Invalido !");
        }


        System.out.printf("Custo da viagem: R$ %.2f%n" ,
                calcularCustoViagem( distancia, consumo, precoCombustivel));
    }
}
