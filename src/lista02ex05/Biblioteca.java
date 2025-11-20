/*Uma biblioteca deseja manter catalogados todos os seus livros. Você foi contratado para
desenvolver este sistema. Sabe-se que o livro é formado pelo seu título, autor, editora, número
de páginas, ano de publicação e situação. O atributo “situação” controla se o livro está
disponível ou não para empréstimo. Logo, esta biblioteca realiza empréstimos e devoluções
dos livros aos seus usuários. Para realizar o empréstimo de um livro, é necessário que o
mesmo esteja disponível, ou seja, que já não tenha sido emprestado anteriormente. Para
realizar a devolução de um livro, o mesmo deve estar como situação indisponível, ou seja,
estar emprestado. Outra funcionalidade que deve ser possível é a exibição em tela dos dados
do livro, como uma espécie de relatório que pode ser implementado por meio do método
toString( ), contendo o título, autor, editora, número de páginas, ano de publicação e a situação
do livro (se está ou não disponível).
Exemplo: “Java – Como Programar, Paul Deitel, Editora Pearson, 968 páginas, 2016,
disponível para empréstimo”.
Para efetuar a instanciação dos livros, definição dos valores de seus atributos e invocar os
métodos de empréstimo, devolução ou relatórios, utilize uma classe de teste.*/
package lista02ex05;

public class Biblioteca {
    private String titulo;
    private String autor;
    private String editora;
    private int numPaginas;
    private int anoPublicacao;
    private boolean disponivel;

    public Biblioteca(String titulo, String autor, String editora, int numPaginas, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.numPaginas = numPaginas;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true; 
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Empréstimo realizado com sucesso.");
        } else {
            System.out.println("O livro não está disponível para empréstimo.");
        }
    }
    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Devolução realizada com sucesso.");
        } else {
            System.out.println("O livro já está disponível na biblioteca.");
        }
    }
    
    @Override
    public String toString() {
        String situacao;
        if (disponivel) {
            situacao = "disponível para empréstimo";
        } else {
            situacao = "indisponível para empréstimo";
        }
        return titulo + ", " + autor + ", " + editora + ", " + numPaginas + " páginas, " + anoPublicacao + ", " + situacao + ".";
    }




}
