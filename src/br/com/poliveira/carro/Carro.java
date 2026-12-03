package br.com.poliveira.carro;

public abstract class Carro {
    private String modelo;
    private int ano;

    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public abstract String getMarca();

    public void exibirInfo() {
        System.out.println(getMarca() + " " + modelo + " (" + ano + ")");
    }
}
