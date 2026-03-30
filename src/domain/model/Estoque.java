package domain.model;

import java.util.List;

public class Estoque {

    public double calcularPrecoMedio(List<Produto> produtos) {
        if (produtos == null || produtos.isEmpty()) {
            return 0.0;
        }
        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .average()
                .orElse(0.0);
    }
}