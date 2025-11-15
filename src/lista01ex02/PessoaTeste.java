package lista01ex02;

public class PessoaTeste {
   public static void main(String[] args) {
    Pessoa pessoa1 = new Pessoa("Roberto", "Masculino", 123, 23, 1.89, 100);
    Pessoa pessoa2 = new Pessoa("Milena", "Feminino", 1827, 19, 1.58, 57);
    Pessoa pessoa3 = new Pessoa("Bolsonaro", "Mito", 777, 283289382, 77.77, 77.77);

    pessoa1.andar();
    pessoa2.correr();
    pessoa3.dormir();
   }

}
