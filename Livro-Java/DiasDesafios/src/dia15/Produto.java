package dia15;

public class Produto {

    //definindo os Atributos
    // Encapsulamento: atributos privados para proteger os dados
    // O acesso e a alteração são controlados pelos métodos Getters e Setters.
    private int id;
    private String nome;
    private String marca;
    private  String fornecedor;
    private double preco;
    private boolean ativo;

    //construindo o construtor tem o mesmo nome da classe;
    public Produto (int id, String nome, String marca, String fornecedor, double preco){
        this.id = id;
        this.nome = nome;
        this.marca = marca;
        this.fornecedor = fornecedor;
        this.preco = preco;
        this.ativo = true;
        //- this.nome: atributo da classe (onde o valor será armazenado).
        //- nome: parâmetro recebido pelo construtor.

    }
    // Metodos geteers e setters para poder controlar como outras classes podem
    // acessar os dados dos atributos de forma controlada
    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getFornecedor() {
        return fornecedor;
    }
    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString (){
        return "ID: " + id +
                " | Nome: " + nome +
                " | Marca: " + marca +
                " | Fornecedor: " + fornecedor +
                " | Preço: " + preco;
    }
}
