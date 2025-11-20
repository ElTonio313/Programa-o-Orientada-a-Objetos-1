package lista02ex05;

public class BibliotecaTeste {
    public static void main(String[] args) {
        Biblioteca livro1 = new Biblioteca("Java – Como Programar", "Paul Deitel", "Editora Pearson", 968, 2016);
        Biblioteca livro2 = new Biblioteca("Clean Code", "Robert C. Martin", "Prentice Hall", 464, 2008);

        System.out.println(livro1);
        livro1.emprestar();
        System.out.println(livro1);
        livro1.devolver();
        System.out.println(livro1);

        System.out.println();

        System.out.println(livro2);
        livro2.emprestar();
        livro2.emprestar(); 
        System.out.println(livro2);
        livro2.devolver();
        System.out.println(livro2);
    }
}
