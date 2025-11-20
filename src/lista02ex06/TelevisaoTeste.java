package lista02ex06;

public class TelevisaoTeste {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 55, "4K");

        System.out.println(tv);
        tv.ligar();
        tv.aumentarCanal();
        tv.aumentarVolume();
        System.out.println(tv);
        tv.diminuirCanal();
        tv.diminuirVolume();
        System.out.println(tv);
        tv.desligar();
        System.out.println(tv);
    }
}
