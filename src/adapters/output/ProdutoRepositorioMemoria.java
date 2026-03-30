package adapters.output;

import domain.model.Produto;
import domain.ports.output.ProdutoRepositoryPort;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoRepositorioMemoria implements ProdutoRepositoryPort {

    private final Map<String, Produto> armazenamento = new HashMap<>();

    @Override
    public void salvar(Produto produto) {
        armazenamento.put(produto.getId(), produto);
    }

    @Override
    public Produto buscarPorId(String id) {
        return armazenamento.get(id);
    }

    @Override
    public void excluirPorId(String id) {
        armazenamento.remove(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(armazenamento.values());
    }
}