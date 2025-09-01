package Tarefa_M7;

/**
 * @author Gabri
 */

public class Livro {

    //propriedades do livro
    private String titulo;
    private String autor;
    private int anoPublicacao;

    //getters e setters do livro
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    //método construtor
    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

    // método para emprestar o livro
    public void emprestar(){
        System.out.println("Tarefa_M7.Livro emprestado");
    }

    // método para devolver o livro
    public void devolver(){
        System.out.println("Tarefa_M7.Livro devolvido");
    }

    // método para exibir as informações do livro
    public void exibirInformacoes(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de publicação: " + anoPublicacao);
    }
}
