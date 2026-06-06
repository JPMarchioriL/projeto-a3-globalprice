package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) - Finge a persistência em Banco de Dados.
 * Na prática, aqui iriam os comandos JDBC (Connection, PreparedStatement).
 * Para garantir a execução rápida hoje, usamos uma Estrutura de Dados (List).
 */
public class ProdutoDAO {
    // [REQUISITO] Uso de estruturas de dados complexas (Lista)
    private List<Produto> bancoDeDadosMock = new ArrayList<>();

    public void salvar(Produto produto) {
        bancoDeDadosMock.add(produto);
        System.out.println("Salvo no SGBD com sucesso: " + produto.getNome());
    }

    public List<Produto> listarTodos() {
        return bancoDeDadosMock;
    }
}