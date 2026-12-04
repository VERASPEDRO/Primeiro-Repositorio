package dia15;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ServiceProdutos {

    private final List<Produto>produtos = new ArrayList<>();
    private int proximoId = 1;


    // Metodo chamado indiceDe para porcurar um nome namlista pelo id
    //- private: o método só pode ser acessado diretamente dentro da classe.
    //- int: o método retorna um número inteiro.
    //- indiceDe: nome do método.
    //- (int id): recebe o ID do produto que queremos procurar.
    private  int indiceDe  (int id){

        //percorrendo a lista.
        //- int i = 0: começa na posição zero.
        //- i < produtos.size(): continua enquanto houver elementos.
        //- i++: avança uma posição a cada repetição.
        for (int i = 0; i < produtos.size(); i++){

            //- produtos.get(i): pega o produto que está naquela posição.
            //- .getId(): consulta o ID desse produto.
            //- == id: compara com o ID que você passou para o método.
            //- return i: se encontrar, devolve a posição do produto.
            if (produtos.get(i).getId() == id) {
                //return -1;
                return i;
            }
        }
            return -1;
    }
        public List<Produto>buscarTodos(){return new ArrayList<>(produtos);}

    public Produto buscarPorId (int id){
        int indice = indiceDe(id);
        if (indice == -1){
            return null;
        }
        return produtos.get(indice);
    }
    public List<Produto>buscarPorNome (String trecho){
        List<Produto>encontrados = new ArrayList<>();
        String alvo = trecho.toLowerCase();

        for (Produto produto : produtos){
            if (produto.getNome().toLowerCase().contains(alvo)){
                encontrados.add(produto);
            }
        }
        return encontrados;
    }
    public Produto inserir (String nome, String marca, String fornecedor, double preco)
    {
        Produto produto = new Produto (proximoId, nome, marca, fornecedor, preco);
        produtos.add(produto);
        proximoId++;
        return produto;
    }
    public  boolean atualizar (int id,String nome, String marca, String fornecedor, double preco){
        Produto produto = buscarPorId(id);
        if (produto == null){
            return false;
        }
        produto.setNome(nome);
        produto.setMarca(marca);
        produto.setFornecedor(fornecedor);
        produto.setPreco(preco);
        return true;
    }
    public boolean remover (int id){
        Produto produto = buscarPorId(id);

        if (produto == null){
            return false;
        }
        produto.setAtivo(false);

        return true;
    }
    public Produto budcarPorMarca (String marca){
        for (Produto produto : produtos){

            if (produto.getMarca().equalsIgnoreCase(marca)){
                return produto;
            }
        }
        return null;

    }
    public int contar () {return produtos.size();}

public void ordenarPorNome () {produtos.sort(Comparator.comparing(Produto::getNome));}

    }
