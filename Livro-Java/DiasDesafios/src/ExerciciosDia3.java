public class ExerciciosDia3 {
    public static void main(String[] args) {

//        1. Crie um programa com uma variável chamada mensagem, inicializada com “Bem-vindo
//        ao mundo!”, e apresente o valor no console.

        String mensagem = "Bem Vindo MY friend !!!";
              System.out.println(mensagem);

//        2. Crie um programa com uma variável chamada idade, inicializada com 15.5. Qual tipo
//        você precisou usar? Escreva a resposta em um comentário no próprio arquivo.
        double idade = 15.5;          //Tipo double
                System.out.println(idade);

//        3. Crie um programa com uma variável chamada curso, inicializada com “JAVA”, e
//        apresente o valor.
        String curso = "JAVA";
             System.out.println(curso);

//        4. Crie um programa que armazene em variáveis o seu primeiro nome e o seu sobrenome, e
//        apresente o sobrenome antes do primeiro nome.
        String nome = "pedro";
        String sobrenome ="veras";
//        5. Crie um programa com uma variável anoNascimento, inicializada com o seu ano de
//        nascimento, e apresente o valor.
        int data_nascimento = 1999;
               System.out.println(data_nascimento);

//        6. Crie um programa que armazene a inicial do seu nome em um char e apresente o valor.
        char inicial = 'P';
              System.out.println(inicial);

//        7. Crie um programa que armazene em variáveis o nome de um produto, o preço e se ele
//        está em promoção (boolean), e apresente tudo em três linhas.
        String produto = "Processador";
        int valor = 1000;
        boolean promocao = false;
               System.out.println(produto);
               System.out.println(valor);
               System.out.println(promocao);

//        8. Crie um programa que armazene o seu nome, a sua cidade e o seu estado, e apresente
//        uma frase completa usando concatenação.
       /// String nome = "PEDRO";
       /// String cidade = "Blumenau";
       /// String estado = "sc";
       /// System.out.println("Meu nome e " + nome + "da cidade de " + cidade + "E o Estado de " + estado);


//        9. Crie um programa com uma constante SALARIO_MINIMO e uma variável salario, e
//        apresente as duas.
        final double SALARIO_MINIMO = 1500.50;
        double salario = 2000;
            System.out.println("Salario Minimo: " + SALARIO_MINIMO);
            System.out.println("salario: " + salario);

//        10. Crie um programa que declare uma variável int, tente atribuir a ela um texto, execute,
//        leia a mensagem de erro e depois corrija.
        int altura = 20;
             System.out.println(idade);

 //       11. Crie um programa que declare uma variável sem inicializar e tente apresentá-la. Leia a
 //       mensagem de erro e depois corrija.
        int largura = 10;
            System.out.println(largura);

//        12. Reescreva o exercício 8 usando var no lugar dos tipos. O programa continua
//        funcionando?
        var nomes = "PEDRO";
        var cidade = "Blumenau";
        var estado = "sc";
                System.out.println("Meu nome e " + nome + "da cidade de " + cidade + "E o Estado de " + estado);




    }
}
