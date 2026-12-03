package br.com.poliveira.carro;

public class Toyota extends Carro {
    public Toyota(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public String getMarca() {
        return "Toyota";
    }
}
