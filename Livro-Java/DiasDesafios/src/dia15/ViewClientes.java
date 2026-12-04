
        package dia15;

import java.util.List;
import java.util.Scanner;

public class ViewClientes {

    private final ControllerClientes controller;
    private final Scanner scanner;

    // Construtor
    public ViewClientes(ControllerClientes controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    // Iniciar o sistema
    public void iniciar() {

        int opcao;

        do {
            apresentarMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscarPorNome();
                case 4 -> atualizar();
                case 5 -> remover();
                case 6 -> ordenarPorNome();
                case 7 -> totalClienteCadastrados();
                case 8 -> buscarPorEmail();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

            System.out.println();

        } while (opcao != 0);
    }

    // Apresentar opções do menu
    private void apresentarMenu() {

        System.out.println("""
                ==============================
                CADASTRO DE CLIENTES
                ==============================
                1 - Cadastrar cliente
                2 - Listar clientes
                3 - Buscar por nome
                4 - Atualizar cliente
                5 - Remover cliente
                6 - Ordenar por nome
                7 - Total de clientes cadastrados
                8 - Buscar cliente por e-mail
                0 - Sair
                ==============================
                """);

        System.out.print("Escolha uma opção: ");
    }

    // Ler opção digitada pelo usuário
    private int lerOpcao() {

        String entrada = scanner.nextLine().strip();

        try {
            return Integer.parseInt(entrada);

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Cadastrar cliente
    private void cadastrar() {

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.println(
                controller.cadastrar(nome, email, telefone, cidade)
        );
    }

    // Buscar cliente pelo nome
    private void buscarPorNome() {

        System.out.print("Digite parte do nome: ");
        String trecho = scanner.nextLine();

        System.out.println(controller.buscarPorNome(trecho));
    }

    // Buscar cliente pelo nome
    private void buscarPorEmail() {
        System.out.println("Digite o e-mail do cliente: ");
        String email = scanner.nextLine();
        System.out.println(controller.buscarPorEmail(email));
    }

    // Atualizar cliente
    private void atualizar() {

        listar();

        System.out.print("Id do cliente que deseja atualizar: ");
        int id = lerOpcao();

        Cliente cliente = controller.buscarPorId(id);

        if (cliente == null) {
            System.out.println("Erro: não existe cliente com o id " + id + ".");
            return;
        }

        System.out.print("Novo nome (" + cliente.getNome() + "): ");
        String nome = scanner.nextLine();

        System.out.print("Novo e-mail (" + cliente.getEmail() + "): ");
        String email = scanner.nextLine();

        System.out.print("Novo telefone (" + cliente.getTelefone() + "): ");
        String telefone = scanner.nextLine();

        System.out.print("Nova cidade (" + cliente.getCidade() + "): ");
        String cidade = scanner.nextLine();

        if (cidade.isEmpty()){
            cidade = cliente.getCidade();
        }

        System.out.println(
                controller.atualizar(id, nome, email, telefone, cidade)
        );
    }

    // Remover cliente
    private void remover() {

        listar();

        System.out.print("Id do cliente que deseja remover: ");
        int id = lerOpcao();
        System.out.println("Deseja realmente remover este cliente? (s/n):");
        String confirmacao = scanner.nextLine();
        if (confirmacao.equalsIgnoreCase("s")) {
            System.out.println(controller.remover(id));
        } else {
            System.out.println("Remoção cancelada.");
        }
    }

    // Ordenar clientes pelo nome
    private void ordenarPorNome() {
        System.out.println(controller.ordenarPorNome());
        // Vamos implementar este método na próxima etapa.

    }

    // Total Clientes
    private void totalClienteCadastrados() {
        System.out.println(controller.totalClientes());
    }

    // Listar clientes
    private void listar() {

        List<Cliente> clientes = controller.buscarTodos();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.printf("%-5s %-20s %-30s %-15s %-15s%n",
                "ID", "NOME", "E-MAIL", "TELEFONE", "CIDADE");

        for (Cliente cliente : clientes) {
            if (cliente.isAtivo()) {

                System.out.printf("%-5d %-20s %-30s %-15s %-15s%n",
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getEmail(),
                        cliente.getTelefone(),
                        cliente.getCidade()

                );
            }
        }
    }}
