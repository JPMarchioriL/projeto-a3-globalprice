package model;

/**
 * Classe mãe que representa a abstração de um item no estoque.
 * Utiliza encapsulamento (atributos privados e métodos públicos).
 */
public class Produto {
    private String nome;
    protected double precoBase; // Protected: permite acesso pelas classes filhas
    private int quantidade;

    public Produto(String nome, double precoBase, int quantidade) {
        this.nome = nome;
        this.precoBase = precoBase;
        this.quantidade = quantidade;
    }

    // Método que será sobrescrito (Polimorfismo)
    public double calcularPrecoFinal() {
        return this.precoBase;
    }

    // Getters
    public String getNome() { return nome; }
    public double getPrecoBase() { return precoBase; }
    public int getQuantidade() { return quantidade; }
}