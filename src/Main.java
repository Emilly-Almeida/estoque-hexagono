import adapters.input.EstoqueController;
import adapters.output.ProdutoRepositorioMemoria;
import application.usecases.GerenciadorEstoqueUseCase;
import domain.ports.input.EstoqueUseCase;
import domain.ports.output.ProdutoRepositoryPort;

public class Main {

    public static void main(String[] args) {

        ProdutoRepositoryPort repositorio = new ProdutoRepositorioMemoria();

        EstoqueUseCase estoqueUseCase = new GerenciadorEstoqueUseCase(repositorio);

        EstoqueController controller = new EstoqueController(estoqueUseCase);

        controller.cadastrar("A01", "Astro A50 X", 1999.99);
        controller.cadastrar("B02", "Mouse G PRO X Superlight", 549.99);
        controller.cadastrar("C03", "Teclado G713", 715.90 );

        controller.consultar("A01");
        controller.exibirPrecoMedio();

        controller.excluir("B02");
        controller.exibirPrecoMedio();
    }
}