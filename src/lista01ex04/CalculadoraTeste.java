package lista01ex04;

public class CalculadoraTeste {
public static void main(String[] args) {
    Calculadora calculadora1 = new Calculadora("cassio", "fx570", "cientifica", 100);

    calculadora1.ligar();

    System.out.println( calculadora1.somar(5, 5));
    System.out.println(calculadora1.subtração(10, 2));
    System.out.println(calculadora1.multiplicação(8, 4));
    System.out.println(calculadora1.divisão(100, 10));
    calculadora1.desligar();
}
}
