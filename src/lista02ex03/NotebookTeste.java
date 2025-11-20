package lista02ex03;

public class NotebookTeste {
    public static void main(String[] args) {
        Notebook notebook1 = new Notebook("Dell", "Inspiron 15", 15.6, "Intel i5", 8, 512);
        Notebook notebook2 = new Notebook("Apple", "MacBook Air", 13.3, "Apple M1", 16, 256);

        notebook1.ligar();
        notebook1.processarInformacoes();
        notebook1.conectarInternet();
        notebook1.desligar();

        System.out.println();

        notebook2.ligar();
        notebook2.processarInformacoes();
        notebook2.conectarInternet();
        notebook2.desligar();
    }
}
