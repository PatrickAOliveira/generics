package br.com.poliveira.carro;

public class Volkswagen extends Carro {
    public Volkswagen(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public String getMarca() {
        return "Volkswagen";
    }
}
