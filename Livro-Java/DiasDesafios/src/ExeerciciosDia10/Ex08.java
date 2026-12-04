package ExeerciciosDia10;

public class Ex08 {
    //09.Crie um método saudacao que receba um nome e devolva uma mensagem de boas-
    //vindas personalizada.
    static String saudacao(String nome) {
        return "Boas-vindas, " + nome;
    }

    public static void main(String[] args) {
        System.out.println(saudacao("pedro"));
    }
}