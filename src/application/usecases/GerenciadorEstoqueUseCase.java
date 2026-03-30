package application.usecases;

import domain.model.Estoque;
import domain.model.Produto;
import domain.ports.input.EstoqueUseCase;
import domain.ports.output.ProdutoRepositoryPort;
import java.util.List;

public class GerenciadorEstoqueUseCase implements EstoqueUseCase {

    private final ProdutoRepositoryPort produtoRepository;
    private final Estoque estoque;

    public GerenciadorEstoqueUseCase(ProdutoRepositoryPort produtoRepository) {
        this.produtoRepository = produtoRepository;
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarProduto(String id, String nome, double preco) {
        Produto produto = new Produto(id, nome, preco);
        produtoRepository.salvar(produto);
    }

    @Override
    public Produto consultarProduto(String id) {
        return produtoRepository.buscarPorId(id);
    }

    @Override
    public void excluirProduto(String id) {
        Produto produto = produtoRepository.buscarPorId(id);
        if (produto == null) {
            throw new IllegalArgumentException("Produto com o ID '" + id + "' não encontrado.");
        }
        produtoRepository.excluirPorId(id);
    }

    @Override
    public double calcularPrecoMedio() {
        List<Produto> produtos = produtoRepository.listarTodos();
        return estoque.calcularPrecoMedio(produtos);
    }
}