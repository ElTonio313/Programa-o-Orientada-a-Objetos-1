package lista06ex02;

public class ColaboradorTeste {
   public static void main(String[] args) {
    Empregado empregado1 = new Empregado("MArcos", "Rua João Caetano", "04/09/2019",
    "Empacotador Chefe", 4989.85, 123);

    Estagiario estagiario1 = new Estagiario("Lucas", "Av 11 de Agosto", "15/06/2025", 
    "estágio em atendente de caixa", 955.69, 8273);

    Empresa empresa1 = new Empresa("Cafés e hortelans", "Rua José de Almeida", "09/02/2023",
    555, "Produz cafés e hortelans", 1487483782);

    Autonomo autonomo1 = new Autonomo("João Bastos", "Casa da mãe joana", "11/11 Shopee", 
    77, "Faz videos pra internet", 989889);

    System.out.println("Empregado:");
    empregado1.imprimirDados();
    System.out.println();

    System.out.println("Estágiario");
    estagiario1.imprimirDados();
    System.out.println();

    System.out.println("Empresa:");
    empresa1.imprimirDados();
    System.out.println();

    System.out.println("Autonomo:");
    autonomo1.imprimirDados();

   }
    
}
