package lista01ex01;

public class CarroTeste {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Uno", "Fiat", "Vermelho", 
        2009, 111111111, "Carbono", "ABC-123");

        Carro carro2 = new Carro("x3", "BMW", "Azul",
        2015, 132867, "Metal", "UCO-991");


        Carro carro3 = new Carro("Camaro", "Chevrolet", "Amarelo",
        2012, 12172891, "Metal", "OAY-76");

        carro1.ligar();
        carro2.acelerar();
        carro3.frear();

        carro1.String();
        carro2.String();
        carro3.String();
    }
}
