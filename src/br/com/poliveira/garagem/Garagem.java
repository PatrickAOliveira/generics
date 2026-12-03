package br.com.poliveira.garagem;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import br.com.poliveira.carro.Carro;

public class Garagem {
    private final List<Carro> carros = new ArrayList<>();

    public <T extends Carro> void adicionar(T carro) {
        carros.add(carro);
    }

    public List<Carro> listarCarros() {
        return Collections.unmodifiableList(carros);
    }

    // Aceita qualquer Collection de Carro ou de subclasses (ex.: List<Honda>,
    // Set<Toyota>)
    public static void exibirColecao(Collection<? extends Carro> colecao) {
        for (Carro carro : colecao) {
            carro.exibirInfo();
        }
    }
}
