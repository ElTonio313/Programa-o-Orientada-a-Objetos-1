package lista02ex02;

public class PessoaTeste {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Ana", "Feminino", "123.456.789-00", 25, 1.65, 60.0);
        pessoa1.andar();
        pessoa1.correr();
        pessoa1.falar();
        pessoa1.dormir();
    }

}
