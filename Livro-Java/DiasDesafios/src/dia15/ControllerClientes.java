
package dia15;

import java.util.List;

public class ControllerClientes {

    private final ServiceClientes service;

    // Construtor
    public ControllerClientes(ServiceClientes service) {
        this.service = service;
    }

    // 1-Cadastrar cliente
    public String cadastrar(String nome, String email, String telefone, String cidade) {

        // Validar nome
        if (nome == null || nome.isBlank()) {
            return "Erro: nome é obrigatório.";
        }

        // Validar e-mail
        if (!email.contains("@")) {
            return "Erro: e-mail inválido.";
        }

        // Verificar e-mail duplicado
        if (service.buscarPorEmail(email) != null) {
            return "Erro: já existe um cliente com esse e-mail.";
        }

        // Validar cidade
        if (cidade == null || cidade.isBlank()) {
            return "Erro: cidade é obrigatória.";
        }

        //validação telefone
        if (!telefone.matches("[0-9]+")) {
            return "Erro: telefone deve conter apenas números.";
        }

        if (telefone.length() != 10 && telefone.length() != 11) {
            return "Erro: telefone deve ter 10 ou 11 dígitos.";
        }

        Cliente cliente = service.inserir(
                nome.strip(),
                email.strip(),
                telefone.strip(),
                cidade.strip()
        );

        return "Cliente cadastrado com sucesso. Id: " + cliente.getId();
    }

    // 2-Listar clientes
    public String listar() {

        List<Cliente> clientes = service.buscarTodos();

        if (clientes.isEmpty()) {
            return "Nenhum cliente cadastrado.";
        }

        StringBuilder saida = new StringBuilder();

        saida.append("--- CLIENTES CADASTRADOS (")
                .append(clientes.size())
                .append(") ---\n");

        for (Cliente cliente : clientes) {
            saida.append(cliente).append("\n");
        }

        return saida.toString().strip();
    }

    // 3-Buscar cliente pelo nome
    public String buscarPorNome(String trecho) {

        if (trecho == null || trecho.isBlank()) {
            return "Erro: informe um texto para a busca.";
        }

        List<Cliente> encontrados = service.buscarPorNome(trecho.strip());

        if (encontrados.isEmpty()) {
            return "Nenhum cliente encontrado com o nome informado.";
        }

        StringBuilder saida = new StringBuilder("--- RESULTADO DA BUSCA ---\n");

        for (Cliente cliente : encontrados) {
            saida.append(cliente).append("\n");
        }

        return saida.toString().strip();
    }

    // 4-Atualizar cliente
    public String atualizar(int id, String nome, String email,
                            String telefone, String cidade) {

        if (service.buscarPorId(id) == null) {
            return "Erro: não existe cliente com o id " + id + ".";
        }

        if (nome.isBlank()) {
            return "Erro: o nome é obrigatório.";
        }

        boolean atualizado = service.atualizar(
                id,
                nome.strip(),
                email.strip(),
                telefone.strip(),
                cidade.strip()
        );
        if (!atualizado) {
            return "Erro ao atualizar o cliente";
        }
        return "Cliente atualizado com sucesso";
    }



    // 5-Remover cliente
    public String remover(int id) {

        boolean removido = service.remover(id);

        if (!removido) {
            return "Erro: não existe cliente com o id " + id + ".";
        }

        return "Cliente removido com sucesso.";
    }

    //6- Buscar cliente pelo ID
    public Cliente buscarPorId(int id) {
        return service.buscarPorId(id);
    }
    //7-Ordenção de cliente

    public String ordenarPorNome() {
        service.ordenarPorNome();
        return "Clientes ordenados por nome com sucesso.";
    }

    public String totalClientes() {
        int total = service.contar();
        return "A quandidade de clientes cadastrados." + total + " Clientes";
    }

    public String buscarPorEmail(String email) {
        Cliente cliente = service.buscarPorEmail(email);
        if (cliente == null) {
            return "Cliente não encontrado. ";
        } else {
            return cliente.toString();
        }

    }
    //buscarTodos
    public List<Cliente> buscarTodos() {
            return service.buscarTodos();
    }

}
