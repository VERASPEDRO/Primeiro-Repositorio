

package dia15;

import java.util.List;
import java.util.Scanner;

public class ViewProdutos {

    // Guarda a referência ao ControllerProdutos
    // A View utiliza o Controller para solicitar as operações
    private final ControllerProdutos controller;

    // Scanner será utilizado para receber os dados digitados pelo usuário
    private final Scanner scanner;

    // Construtor: recebe o Controller e o Scanner
    // this.controller representa o atributo da classe
    // controller representa o parâmetro recebido
    public ViewProdutos(ControllerProdutos controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    // Método responsável por iniciar o menu de produtos
    public void iniciar() {

        // Variável que armazenará a opção escolhida pelo usuário
        int opcao;

        // DO-WHILE executa o menu pelo menos uma vez
        do {

            // Exibe as opções disponíveis
            apresentarMenu();

            // Recebe a opção digitada
            opcao = lerOpcao();

            // SWITCH verifica qual opção foi escolhida
            switch (opcao) {

                case 1 -> cadastrar();       // Cadastrar produto
                case 2 -> listar();          // Listar produtos
                case 3 -> buscarPorNome();   // Pesquisar pelo nome
                case 4 -> atualizar();       // Atualizar produto
                case 5 -> remover();         // Remover produto
                case 6 -> buscarPorId();     // Pesquisar pelo ID

                // Encerra o cadastro de produtos
                case 0 -> System.out.println("Encerrando o cadastro de produtos.");

                // Executado quando o usuário digita uma opção inexistente
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

            // Pula uma linha para melhorar a organização do menu
            System.out.println();

            // Continua repetindo enquanto a opção for diferente de zero
        } while (opcao != 0);
    }


    // Método responsável por apresentar o menu na tela
    private void apresentarMenu() {

        // TEXT BLOCK permite escrever textos em várias linhas
        System.out.println("""
                ==============================
                CADASTRO DE PRODUTOS
                ==============================
                1 - Cadastrar produto
                2 - Listar produtos
                3 - Buscar por nome
                4 - Atualizar produto
                5 - Remover produto
                6 - Buscar produto por ID
                0 - Voltar ao menu principal
                ==============================
                """);

        // Solicita uma opção ao usuário
        System.out.print("Escolha uma opção: ");
    }


    // Método responsável por ler a opção digitada
    private int lerOpcao() {

        // nextLine() recebe o texto digitado
        // strip() remove espaços no início e no final
        String entrada = scanner.nextLine().strip();

        // TRY tenta converter o texto para número inteiro
        try {

            // parseInt transforma String em int
            return Integer.parseInt(entrada);

            // CATCH trata o erro caso o texto não seja um número válido
        } catch (NumberFormatException e) {

            // Retorna -1 para representar uma opção inválida
            return -1;
        }
    }


    // Método responsável por cadastrar um produto
    private void cadastrar() {

        // Solicita o nome do produto
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        // Solicita a marca
        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        // Solicita o fornecedor
        System.out.print("Fornecedor: ");
        String fornecedor = scanner.nextLine();

        // Solicita o preço
        System.out.print("Preço: ");

        double preco;

        // Tenta converter o texto digitado para double
        try {
            preco = Double.parseDouble(
                    scanner.nextLine().strip().replace(",", ".")
            );

            // Trata valores que não podem ser convertidos
        } catch (NumberFormatException e) {
            System.out.println("Erro: informe um preço válido.");
            return;
        }

        // Encaminha os dados ao Controller
        // O Controller solicita ao Service o cadastro
        System.out.println(
                controller.inserir(nome, marca, fornecedor, preco)
        );
    }


    // Método responsável por pesquisar produtos pelo nome
    private void buscarPorNome() {

        // Solicita um trecho do nome
        System.out.print("Digite parte do nome: ");
        String trecho = scanner.nextLine();

        // Solicita ao Controller a pesquisa
        List<Produto> encontrados = controller.buscarPorNome(trecho);

        // Verifica se a lista retornada está vazia
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }

        // Exibe os produtos encontrados
        for (Produto produto : encontrados) {
            System.out.println(produto);
        }
    }


    // Método responsável por atualizar um produto
    private void atualizar() {

        // Exibe os produtos cadastrados antes de solicitar o ID
        listar();

        // Solicita o ID do produto que será atualizado
        System.out.print("ID do produto que deseja atualizar: ");
        int id = lerOpcao();

        // Procura o produto pelo ID
        Produto produto = controller.buscarPorId(id);

        // Verifica se o produto existe
        if (produto == null) {
            System.out.println("Erro: produto não encontrado.");
            return;
        }

        // Solicita o novo nome
        // Mostra o nome atual entre parênteses
        System.out.print("Novo nome (" + produto.getNome() + "): ");
        String nome = scanner.nextLine();

        // Solicita a nova marca
        System.out.print("Nova marca (" + produto.getMarca() + "): ");
        String marca = scanner.nextLine();

        // Solicita o novo fornecedor
        System.out.print("Novo fornecedor (" + produto.getFornecedor() + "): ");
        String fornecedor = scanner.nextLine();

        // Solicita o novo preço
        System.out.print("Novo preço (" + produto.getPreco() + "): ");
        String entradaPreco = scanner.nextLine().strip();

        double preco;

        // Se o usuário deixar o preço vazio, mantém o preço atual
        if (entradaPreco.isEmpty()) {
            preco = produto.getPreco();

            // Caso tenha digitado um valor, tenta convertê-lo
        } else {
            try {
                preco = Double.parseDouble(
                        entradaPreco.replace(",", ".")
                );

            } catch (NumberFormatException e) {
                System.out.println("Erro: informe um preço válido.");
                return;
            }
        }

        // Se o nome estiver vazio, mantém o nome atual
        if (nome.isEmpty()) {
            nome = produto.getNome();
        }

        // Se a marca estiver vazia, mantém a marca atual
        if (marca.isEmpty()) {
            marca = produto.getMarca();
        }

        // Se o fornecedor estiver vazio, mantém o fornecedor atual
        if (fornecedor.isEmpty()) {
            fornecedor = produto.getFornecedor();
        }

        // Encaminha os novos dados ao Controller
        boolean atualizado = controller.atualizar(
                id, nome, marca, fornecedor, preco
        );

        // Informa o resultado da operação
        if (atualizado) {
            System.out.println("Produto atualizado com sucesso.");
        } else {
            System.out.println("Não foi possível atualizar o produto.");
        }
    }


    // Método responsável por remover um produto
    private void remover() {

        // Exibe os produtos cadastrados
        listar();

        // Solicita o ID do produto que será removido
        System.out.print("ID do produto que deseja remover: ");
        int id = lerOpcao();

        // Verifica se o produto existe antes de pedir confirmação
        Produto produto = controller.buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        // Solicita confirmação antes de excluir
        System.out.print("Deseja realmente remover este produto? (s/n): ");
        String confirmacao = scanner.nextLine();

        // Verifica se o usuário confirmou a remoção
        if (confirmacao.equalsIgnoreCase("s")) {

            // Encaminha a solicitação ao Controller
            boolean removido = controller.remover(id);

            // Exibe o resultado
            if (removido) {
                System.out.println("Produto removido com sucesso.");
            } else {
                System.out.println("Não foi possível remover o produto.");
            }

        } else {
            System.out.println("Remoção cancelada.");
        }
    }


    // Método responsável por buscar um produto pelo ID
    private void buscarPorId() {

        // Solicita o ID ao usuário
        System.out.print("Digite o ID do produto: ");
        int id = lerOpcao();

        // Solicita ao Controller a pesquisa
        Produto produto = controller.buscarPorId(id);

        // Verifica se o produto foi encontrado
        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        // Exibe os dados do produto
        System.out.println(produto);
    }


    // Método responsável por listar todos os produtos
    private void listar() {

        // Solicita ao Controller a lista de produtos
        List<Produto> produtos = controller.buscarTodos();

        // Verifica se a lista está vazia
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        // printf permite organizar os dados em colunas
        // %-5s reserva espaço para o texto alinhado à esquerda
        // %-12s reserva espaço para o preço
        System.out.printf("%-5s %-20s %-20s %-20s %-12s%n",
                "ID", "NOME", "MARCA", "FORNECEDOR", "PREÇO");

        // Percorre todos os produtos recebidos
        for (Produto produto : produtos) {

            // Exibe os atributos de cada produto em uma linha
            // %d representa inteiro
            // %s representa texto
            // %.2f representa número decimal com duas casas
            System.out.printf("%-5d %-20s %-20s %-20s %-12.2f%n",
                    produto.getId(),
                    produto.getNome(),
                    produto.getMarca(),
                    produto.getFornecedor(),
                    produto.getPreco()
            );
        }
    }
}
