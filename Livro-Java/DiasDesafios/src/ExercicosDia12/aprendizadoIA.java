package ExercicosDia12;
import java.util.ArrayList;
import java.util.List;
public class aprendizadoIA {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>();

        frutas.add("Mamão");
        frutas.add("Abacaxi");
        frutas.add("Laranja");

// Inserir na posição 1
        frutas.add(1, "Manga");

// Substituir posição 0
        frutas.set(0, "Uva");

// Consultar elemento
        System.out.println(frutas.get(1));

// Verificar existência
        System.out.println(frutas.contains("Laranja"));

// Consultar posição
        System.out.println(frutas.indexOf("Laranja"));

// Remover posição 0
        frutas.remove(0);
    }
}
