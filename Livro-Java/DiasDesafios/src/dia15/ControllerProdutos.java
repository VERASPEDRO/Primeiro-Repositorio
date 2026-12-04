package dia15;


import java.util.List;

public class ControllerProdutos {

    // Cria uma referência ao ServiceProdutos
    // O Controller utiliza o Service para executar as operações
    private final ServiceProdutos service;

    // Construtor que recebe o ServiceProdutos
    // Permite que o Controller utilize os métodos do Service
    public ControllerProdutos(ServiceProdutos service) {
        this.service = service;
    }

    // 1 - Cadastrar produto
    // Recebe os dados da View e encaminha para o Service
    // Retorna o produto que foi cadastrado
    public Produto inserir(String nome, String marca, String fornecedor, double preco) {
        return service.inserir(nome, marca, fornecedor, preco);
    }

    // 2 - Buscar todos os produtos
    // Solicita ao Service a lista completa de produtos
    public List<Produto> buscarTodos() {
        return service.buscarTodos();
    }

    // 3 - Buscar produto pelo ID
    // Encaminha o ID para o Service realizar a pesquisa
    public Produto buscarPorId(int id) {
        return service.buscarPorId(id);
    }

    // 4 - Buscar produtos pelo nome
    // Encaminha o trecho do nome para o Service pesquisar
    public List<Produto> buscarPorNome(String trecho) {
        return service.buscarPorNome(trecho);
    }

    // 5 - Atualizar produto
    // Encaminha o ID e os novos dados para o Service
    // Retorna true se atualizar e false se não encontrar
    public boolean atualizar(int id, String nome, String marca, String fornecedor, double preco) {
        return service.atualizar(id, nome, marca, fornecedor, preco);
    }

    // 6 - Remover produto
    // Encaminha o ID para o Service realizar a remoção
    public boolean remover(int id) {
        return service.remover(id);
    }

    // 7 - Contar produtos
    // Solicita ao Service a quantidade de produtos cadastrados
    public int contar() {
        return service.contar();
    }
}
