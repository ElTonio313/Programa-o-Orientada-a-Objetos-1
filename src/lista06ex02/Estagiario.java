package lista06ex02;

public class Estagiario extends Funcionario{
    private int ciee;

    public Estagiario(String nome, String endereco, String dataInicio, String funcao, double salario, int ciee) {
        super(nome, endereco, dataInicio, funcao, salario);
        this.ciee = ciee;
    };

    public void imprimirDados(){
        super.imprimirDados();
        System.out.println("CIEE: " + this.ciee);
    }
}
