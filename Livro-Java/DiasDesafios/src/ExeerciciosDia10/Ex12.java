package ExeerciciosDia10;

public class Ex12 {
    //12. Crie um método validarSenha que receba uma senha e devolva true se ela tiver mais
    //de 5 caracteres.

    static boolean validarSenha (String minhaconta){
        return minhaconta.length() >5;

    }

    public static void main(String[] args) {
        System.out.println(validarSenha("Minhac"));
    }
}
