import java.util.ArrayList;
import java.util.List;

import br.com.poliveira.carro.Carro;
import br.com.poliveira.carro.Honda;
import br.com.poliveira.carro.Toyota;
import br.com.poliveira.carro.Volkswagen;
import br.com.poliveira.garagem.Garagem;

public class App {
    public static void main(String[] args) throws Exception {
        Garagem garagem = new Garagem();

        garagem.adicionar(new Honda("Civic", 2023));
        garagem.adicionar(new Toyota("Corolla", 2024));
        garagem.adicionar(new Volkswagen("Golf", 2022));

        System.out.println("=== Carros na Garagem ===");
        for (Carro carro : garagem.listarCarros()) {
            carro.exibirInfo();
        }

        // Exemplo de lista específica de um subtipo passada para método com <? extends
        // Carro>
        List<Honda> apenasHondas = new ArrayList<>();
        apenasHondas.add(new Honda("HR-V", 2024));

        System.out.println("\n=== Lista específica de Honda ===");
        Garagem.exibirColecao(apenasHondas);
    }
}
