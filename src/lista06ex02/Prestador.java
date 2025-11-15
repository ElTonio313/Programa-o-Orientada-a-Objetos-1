package lista06ex02;

public class Prestador extends Colaborador{
    protected double valorHora;
    protected String tipoServico;

    public Prestador(String nome, String endereco, String dataInicio, double valorHora, String tipoServico) {
        super(nome, endereco, dataInicio);
        this.valorHora = valorHora;
        this.tipoServico = tipoServico;
    }

    public void imprimirDados(){
        super.imprimirDados();
        System.out.println("Valor da Hora: " + this.valorHora);
        System.out.println("Tipo de serviço: " + this.tipoServico);
    }
}
