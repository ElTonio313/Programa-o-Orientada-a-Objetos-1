/* Desenvolva um sistema para uma televisão. A televisão possui uma marca, polegadas e
resolução. Sabe-se que a TV pode ligar, desligar, alterar o canal para cima, alterar o canal
para baixo, aumentar volume e abaixar volume do som. Ao invocar o método para alterar o
canal para cima, será acrescentado 1 ao canal atual se ela estiver ligada. Exemplo: se a TV
está ligada e sintonizada no canal 15, ao selecionar a funcionalidade alterar canal para cima,
o canal selecionado passará a ser o 16, se invocado novamente, passará a ser o 17, e assim
por diante. O limite máximo de canais é 99, ou seja, ao chegar no canal 99 e o método alterar
canal para cima for invocado novamente, o novo canal será 1. Importante: para que o canal
seja alterado, a tv deve estar ligada.
Para o método alterar canal para baixo, deve ser decrementado 1 ao canal atual, sendo que
o limite mínimo do número é 1. Caso o canal atual esteja em 1, ao ser invocado novamente
o método de alterar canal para baixo, o canal deverá ser 99.
Para o volume, o valor mínimo e máximo é 0 e 30, respectivamente. Ao chegar no mínimo, o
valor deve permanecer em 0 e, ao chegar no máximo, deve permanecer em 30. Além disso,
deve ser possível exibir um relatório contendo todos os dados da TV por meio do método
toString( ), como marca, polegadas, resolução, canal que está sintonizada e volume atual do
som. Para efetuar a instanciação da televisão, definição dos valores de seus atributos e
invocação de métodos, utilize uma classe de teste.*/
package lista02ex06;

public class Televisao {
    private String marca;
    private int polegadas;
    private String resolucao;
    private boolean ligada;
    private int canal;
    private int volume;

    public Televisao(String marca, int polegadas, String resolucao) {
        this.marca = marca;
        this.polegadas = polegadas;
        this.resolucao = resolucao;
        this.ligada = false;
        this.canal = 1;
        this.volume = 15;
    }

    public void ligar() {
        ligada = true;
        System.out.println("Televisão ligada.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Televisão desligada.");
    }

    public void aumentarCanal() {
        if (ligada) {
            canal += 1;
        }
        if (canal > 99) {
            canal = 1;
        }
        System.out.println("Canal: " + canal);
    }

    public void diminuirCanal() {
        if (ligada) {
            if (canal == 1) {
                canal = 99;
            } else {
                canal -= 1;
            }
        }
        System.out.println("Canal: " + canal);
    }

    public void aumentarVolume() {
        if (ligada && volume < 30) {
            volume++;
        }
        System.out.println("Volume: " + volume);
    }

    public void diminuirVolume() {
        if (ligada && volume > 0) {
            volume--;
        }
        System.out.println("Volume: " + volume);
    }

    @Override
    public String toString() {
        return "Televisao{" +
                "marca='" + marca + '\'' +
                ", polegadas=" + polegadas +
                ", resolucao='" + resolucao + '\'' +
                ", ligada=" + ligada +
                ", canal=" + canal +
                ", volume=" + volume +
                '}';
    }
}
