package Figuras;

import ponto.Ponto;

public class Cilindro extends Figura{
    private double raio;
    private double altura;
    private Ponto ponto;

    public Cilindro(double raio, double altura, Ponto ponto) {
        this.raio = raio;
        this.altura = altura;
        this.ponto = ponto;
    }

    public double calcularArea() {
        double area;
        area = 2 * Math.PI * raio * (raio + altura);
        return area;
    }

    public double calcularVolume() {
        double volume;
        volume = Math.PI * raio * raio * altura;
        return volume;
    }
}


