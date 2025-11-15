/*Desenvolva um sistema de calculadora. Cada calculadora é identificada por sua marca,
modelo, tipo e memória interna. Além disso, cada calculadora pode ligar, desligar, realizar os
cálculos de soma, subtração, multiplicação e divisão. Para instanciar e atribuir os valores para
cada calculadora, declare uma classe de teste. */
package lista01ex04;

public class Calculadora {
    private String marca;
    private String modelo;
    private String tipo;
    private int memoria;


    public Calculadora(String marca, String modelo, String tipo, int memoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.memoria = memoria;
    }

    public void ligar(){
        System.out.println("Ligando");
    }

    public void desligar(){
        System.out.println("Desligando");
    }

    public double somar(double x, double y){
            return x+y;
    }

    public double subtração(double x, double y){
        return x-y;
    }

    public double multiplicação(double x, double y){
        return x*y;
    }

    public double divisão(double x, double y){
        return x/y;
    }
}
