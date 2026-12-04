package dia15;


public class Cliente {

    // Atributos
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cidade;
    private boolean ativo;

    // Construtor
    public Cliente(int id, String nome, String email, String telefone, String cidade) {

        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
        this.ativo = true; // Todo cliente começa ativo
    }

    // Getters e Setters

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Representação do cliente em texto
    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Email: " + email +
                " | Telefone: " + telefone +
                " | Cidade: " + cidade +
                " | Ativo: " + ativo;
    }
}
