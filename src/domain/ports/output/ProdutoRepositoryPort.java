package domain.ports.output;

import domain.model.Produto;
import java.util.List;

public interface ProdutoRepositoryPort {

    void salvar(Produto produto);
    Produto buscarPorId(String id);
    void excluirPorId(String id);
    List<Produto> listarTodos();
}