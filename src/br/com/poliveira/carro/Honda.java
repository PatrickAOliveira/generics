package br.com.poliveira.carro;

public class Honda extends Carro {
    public Honda(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public String getMarca() {
        return "Honda";
    }
}
