package domain.model;

public class Produto {

    private String id;
    private String nome;
    private double preco;

    public Produto(String id, String nome, double preco) {
        validarNome(nome);
        validarPreco(preco);
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
    }

    private void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
    }

    public String getId()    { return id; }
    public String getNome()  { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return "Produto{id='" + id + "', nome='" + nome + "', preco=" + preco + "}";
    }
}