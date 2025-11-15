/*3. Desenvolva um sistema para instanciar notebooks. Sabe-se que cada notebook é identificado
por uma marca, modelo, polegadas da tela, modelo do processador, quantidade de memória
ram e capacidade de armazenamento. Como comportamento, cada notebook pode ligar,
desligar, processar informações e conectar à internet. Para instanciar objetos e atribuir os
valores para cada notebook, declare uma classe de teste que conterá o método main. */
package lista01ex03;

public class Notebooks {
    private String marca;
    private String modelo;
    private double polegadasTela;
    private String processador;
    private int memoriaRam;
    private int armazenamento;

    public Notebooks(String marca, String modelo, double polegadasTela, String processador, int memoriaRam,
            int armazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.polegadasTela = polegadasTela;
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.armazenamento = armazenamento;
    }

    public void ligar(){
        System.out.println(marca + " " + modelo + " ligando");
    }

    public void desligar() {
        System.out.println(marca + " " + modelo + " desligando");
    }

    public void processarInformacoes(){
        System.out.println(marca + " " + modelo + " processando informações");
    }

    public void conectarInternet(){
        System.out.println(marca + " " + modelo + " conectando a internet");
    }
    
}
