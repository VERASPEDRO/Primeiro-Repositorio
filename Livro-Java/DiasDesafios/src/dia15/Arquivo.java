
package dia15;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;

public class Arquivo {

    public static void main(String[] args) throws IOException {

        // Informa o caminho do arquivo.
        Path caminho = Path.of("clientes.txt");

        // Lê todas as linhas do arquivo.
        List<String> linhas = Files.readAllLines(caminho);

        // Percorre cada linha encontrada.
        for (String linha : linhas) {

            // Separa o texto toda vez que encontra um ponto e vírgula.
            String[] dados = linha.split(";");

            // Pega a primeira parte do texto: o nome.
            String nome = dados[0];

            // Pega a segunda parte do texto: a cidade.
            String cidade = dados[1];

            // Mostra as informações separadas.
            System.out.println("Nome: " + nome);
            System.out.println("Cidade: " + cidade);

            System.out.println("----------------");
        }
    }
}

