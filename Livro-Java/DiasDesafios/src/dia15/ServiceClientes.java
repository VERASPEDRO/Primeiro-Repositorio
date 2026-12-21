package dia15;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;



public class ServiceClientes {

    private final List<Cliente>clientes = new ArrayList<>();
    private int proximoId = 1;
    private Path arquivo = Paths.get("clientes.txt");


    //==================================================
    public void salvarClientes (){

        List<String> linhas = new ArrayList<>();

            for (Cliente cliente : clientes){
                String linha = cliente.getId() + ";" +
                cliente.getNome() + ";" +
                cliente.getEmail() + ";" +
                cliente.getTelefone() + ";" +
                cliente.getCidade() + ";" +
                cliente.isAtivo();

                linhas.add(linha);
            }
            try {
                Files.write(arquivo, linhas);

                System.out.println("clientes salvo com sucesso !");

            } catch (IOException e) {
                System.out.println("Erro ao salvar clientes: " + e.getMessage());
            }
    }
  //=======================================================

     public void carregarClientes(){
         if (!Files.exists(arquivo)){
             return;
         }

         try {
             List<String> linhas = Files.readAllLines(arquivo);

             for (String linha : linhas) {

                 String[] dados = linha.split(";");

                 int id = Integer.parseInt(dados[0]);

                 String nome = dados[1];
                 String email = dados[2];
                 String telefone = dados[3];
                 String cidade = dados[4];

                 boolean ativo = Boolean.parseBoolean(dados[5]);

                 Cliente cliente = new Cliente(id, nome, email, telefone, cidade);

                 cliente.setAtivo(ativo);

                 clientes.add(cliente);

                 if (id >= proximoId) {
                     proximoId = id + 1;
                 }

                 System.out.println("Linha lida: " + linha);
                 System.out.println("Primeiro campo: " + dados[0]);
             }
         } catch (IOException e) {
             System.out.println("Erro ao carregar clientes:" + e.getMessage());
         }
     }

    /** Localiza a posição de um cliente na lista pelo id. Devolve -1
     se não existir. */
    private  int indiceDe (int id){
        for (int i = 0; i < clientes.size(); i++){
            if (clientes.get (i). getId() == id){
                return i;
            }
        }
        return  -1;
    }
    /** Devolve uma cópia da lista, para que ninguém de fora altere a
     original. */
    public List<Cliente>buscarTodos(){
        return new ArrayList<>(clientes);
    }
    /** Devolve o cliente com o id informado, ou null se não existir.
     */
    public Cliente buscarPorId (int id){
        int indice = indiceDe(id);
        if (indice == -1){
            return null;
        }
        return clientes.get(indice);
    }
    /** Busca clientes cujo nome contenha o texto informado (sem
     diferenciar maiúsculas). */
    public  List<Cliente> buscarPorNome (String trecho){
        List<Cliente>encontrados = new ArrayList<>();
        String alvo = trecho.toLowerCase();

        for (Cliente cliente : clientes){
            if (cliente.getNome().toLowerCase().contains(alvo)){
                encontrados.add(cliente);
            }
        }
        return encontrados;

    }
    /** Cria um novo cliente, atribuindo o próximo id automaticamente.
     */
    public Cliente inserir (String nome, String email, String telefone, String cidade)
    {
        Cliente cliente = new Cliente(proximoId, nome, email, telefone, cidade);
        clientes.add(cliente);
        proximoId++;
        return cliente;
}
    /** Atualiza os dados de um cliente existente. Devolve false se o
     id não existir. */
        public boolean atualizar (int id, String nome, String email, String
                telefone, String cidade){
            Cliente cliente = buscarPorId(id);
            if (cliente == null){
                return false;
            }
            cliente.setNome(nome);
            cliente.setEmail(email);
            cliente.setTelefone(telefone);
            cliente.setCidade(cidade);
            return true;
        }
        /** Remove um cliente. Devolve false se o id não existir. */

        public boolean remover(int id) {

            // Procura o cliente pelo ID
            Cliente cliente = buscarPorId(id);

            // Verifica se o cliente existe
            if (cliente == null) {
                return false;
            }

            // Desativa o cliente
            cliente.setAtivo(false);

            return true;
        }

    ///Impeça o cadastro de dois clientes com o mesmo e-mail.
    public Cliente buscarPorEmail(String email) {
        for (Cliente cliente : clientes) {

            if (cliente.getEmail().equalsIgnoreCase(email)){
                return cliente;
            }

        }
return null;

    }
       public  int contar (){
           return clientes.size();
       }

    public void ordenarPorNome (){
       clientes.sort(Comparator.comparing(Cliente::getNome));
        }
    }

