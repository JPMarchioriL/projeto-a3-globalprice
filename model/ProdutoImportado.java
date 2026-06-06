package model;

/**
 * Classe filha que herda de Produto.
 * Aplica regra de negócio para cenários voláteis (taxa de importação).
 */
public class ProdutoImportado extends Produto {
    private double taxaImportacao = 1.20; // Acréscimo de 20%

    public ProdutoImportado(String nome, double precoBase, int quantidade) {
        super(nome, precoBase, quantidade); // Reaproveita o construtor da superclasse
    }

    // [REQUISITO] Polimorfismo: Sobrescrita de método
    @Override
    public double calcularPrecoFinal() {
        return this.precoBase * taxaImportacao;
    }
}