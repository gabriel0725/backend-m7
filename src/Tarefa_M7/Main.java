package Tarefa_M7;

/**
 * @author Gabri
 */

public class Main {
    public static void main(String[] args) {
        //instanciando/iniciando o objeto livro
        Livro meuLivro1 = new Livro("American Gods", "Neil Gaiman", 2001);

        //chamada dos metodos para exibir informações dos livros e emprestar
        meuLivro1.exibirInformacoes();
        meuLivro1.emprestar();

        System.out.println("====================================================================");
        //instanciando/iniciando o objeto livro
        Livro meuLivro2 = new Livro("Ciclo das trevas", "Peter V Brett", 2015);

        //chamada dos metodos para exibir informações dos livros e emprestar
        meuLivro2.exibirInformacoes();
        meuLivro2.emprestar();

        System.out.println("====================================================================");
        //chamada dos metodos para devolver os livros
        meuLivro1.devolver();
        meuLivro2.devolver();
    }
}
