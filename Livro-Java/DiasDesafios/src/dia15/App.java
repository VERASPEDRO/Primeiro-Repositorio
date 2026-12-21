package dia15;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Cria um Scanner para receber os dados digitados pelo usuário
        Scanner scanner = new Scanner(System.in);

        ServiceClientes serviceClientes = new ServiceClientes();

        //carregar os clientes ao iniciar
        serviceClientes.carregarClientes();



        ControllerClientes controllerClientes =
                new ControllerClientes(serviceClientes);

        ViewClientes viewClientes =
                new ViewClientes(controllerClientes, scanner);



        ServiceProdutos serviceProdutos = new ServiceProdutos();

        ControllerProdutos controllerProdutos =
                new ControllerProdutos(serviceProdutos);

        ViewProdutos viewProdutos =
                new ViewProdutos(controllerProdutos, scanner);



        viewClientes.iniciar();


        viewProdutos.iniciar();



        // Salva os clientes ao encerrar
        serviceClientes.salvarClientes();

        scanner.close();
    }
}