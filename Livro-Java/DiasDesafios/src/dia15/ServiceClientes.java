package dia15;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class ServiceClientes {

    private final List<Cliente>clientes = new ArrayList<>();
    private int proximoId = 1;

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

