package adapters.input;

import domain.model.Produto;
import domain.ports.input.EstoqueUseCase;

public class EstoqueController {

    private final EstoqueUseCase estoqueUseCase;

    public EstoqueController(EstoqueUseCase estoqueUseCase) {
        this.estoqueUseCase = estoqueUseCase;
    }

    public void cadastrar(String id, String nome, double preco) {
        estoqueUseCase.cadastrarProduto(id, nome, preco);
        System.out.println("[Controller] Produto cadastrado: " + nome);
    }

    public void consultar(String id) {
        Produto produto = estoqueUseCase.consultarProduto(id);
        if (produto != null) {
            System.out.println("[Controller] Encontrado: " + produto);
        } else {
            System.out.println("[Controller] Produto não encontrado: id=" + id);
        }
    }

    public void excluir(String id) {
        estoqueUseCase.excluirProduto(id);
        System.out.println("[Controller] Produto excluido: id=" + id);
    }

    public void exibirPrecoMedio() {
        double media = estoqueUseCase.calcularPrecoMedio();
        System.out.printf("[Controller] Preço médio do estoque: R$ %.2f%n", media);
    }
}