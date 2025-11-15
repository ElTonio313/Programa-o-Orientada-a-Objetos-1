package lista06ex02;

public class Empregado extends Funcionario{
    private int carteiraTrabalho;

    public Empregado(String nome, String endereco, String dataInicio, String funcao, double salario,
            int carteiraTrabalho) {
        super(nome, endereco, dataInicio, funcao, salario);
        this.carteiraTrabalho = carteiraTrabalho;
    }

    public void imprimirDados(){
        super.imprimirDados();
        System.out.println("Carteira de trabalho: " + this.carteiraTrabalho);
    }
}
