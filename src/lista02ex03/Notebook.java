/*Desenvolva um sistema para manter registros de notebook. Sabe-se que cada notebook é
identificado por uma marca, modelo, polegadas da tela, modelo do processador, quantidade
de memória ram e capacidade de armazenamento. Como comportamento, cada notebook
pode ligar, desligar, processar informações e conectar à internet. Ao invocar os métodos de
um determinado notebook, o sistema deve exibir uma mensagem da ação realizada pelo
notebook, como por exemplo: ao invocar o método ligar a mensagem “<modelo do notebook>
está ligando.” deve ser mostrada, ao invocar o método processar informações a mensagem
“<modelo do notebook está processando informações” deve ser exibida, entre outras. Para
instanciar objetos, atribuir os valores para cada notebook e invocar os métodos de cada um,
declare uma classe de teste que conterá o método main.*/
package lista02ex03;

public class Notebook {
    private String marca;
    private String modelo;
    private double polegadasTela;
    private String modeloProcessador;
    private int memoriaRam;
    private int capacidadeArmazenamento;

    public Notebook(String marca, String modelo, double polegadasTela, String modeloProcessador, int memoriaRam, int capacidadeArmazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.polegadasTela = polegadasTela;
        this.modeloProcessador = modeloProcessador;
        this.memoriaRam = memoriaRam;
        this.capacidadeArmazenamento = capacidadeArmazenamento;
    }

    public void ligar() {
        System.out.println(this.modelo + " está ligando.");
    }

    public void desligar() {
        System.out.println(this.modelo + " está desligando.");
    }

    public void processarInformacoes() {
        System.out.println(this.modelo + " está processando informações.");
    }

    public void conectarInternet() {
        System.out.println(this.modelo + " está conectando à internet.");
    }
}
