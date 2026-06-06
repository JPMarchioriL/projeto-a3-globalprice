package controller;

import model.Produto;
import model.ProdutoImportado;
import model.ProdutoDAO;

public class ProdutoController {
    private ProdutoDAO dao;

    public ProdutoController() {
        this.dao = new ProdutoDAO();
    }

    /**
     * Recebe os dados da interface gráfica, trata os erros e envia para o Model.
     */
    public String processarCadastro(String nome, String precoStr, String qtdStr, boolean isImportado) {
        try {
            // [REQUISITO] Tratamento de Exceções: Tenta converter texto em número
            double preco = Double.parseDouble(precoStr.replace(",", "."));
            int qtd = Integer.parseInt(qtdStr);

            // Regra de negócio computacional
            if (qtd < 0) {
                return "Erro: O estoque não pode ser negativo!";
            }

            Produto p;
            if (isImportado) {
                p = new ProdutoImportado(nome, preco, qtd);
            } else {
                p = new Produto(nome, preco, qtd);
            }

            dao.salvar(p);
            return "Sucesso! Preço final de venda calculado: R$ " + String.format("%.2f", p.calcularPrecoFinal());

        } catch (NumberFormatException e) {
            // [REQUISITO] Captura erro de digitação do usuário
            return "Erro: Digite apenas números válidos em Preço e Quantidade.";
        } catch (Exception e) {
            return "Erro inesperado: " + e.getMessage();
        }
    }
}