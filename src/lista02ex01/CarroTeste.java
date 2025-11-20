package lista02ex01;

public class CarroTeste {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Model S", "Tesla", "Vermelho", 2020,
        "123456789", "5 YJSA1E26LF123456", "ABC-1234");

        carro1.ligar();
        carro1.acelerar();
        carro1.frear();
        carro1.desligar();
    }
}
