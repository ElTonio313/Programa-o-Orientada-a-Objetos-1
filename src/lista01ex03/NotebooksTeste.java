package lista01ex03;

public class NotebooksTeste {
    public static void main(String[] args) {
        Notebooks note1 = new Notebooks("Acer", "Nitro", 17.98, "Ryzen 5000", 8, 128);

        note1.ligar();
        note1.conectarInternet();
        note1.processarInformacoes();
        note1.desligar();
    }
}
