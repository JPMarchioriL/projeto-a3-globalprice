package view;

import controller.ProdutoController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Interface Gráfica simples utilizando Java Swing.
 */
public class TelaPrincipal extends JFrame {

    private ProdutoController controller;
    private JTextField txtNome, txtPreco, txtQtd;
    private JCheckBox chkImportado;

    public TelaPrincipal() {
        controller = new ProdutoController();
        configurarTela();
    }

    private void configurarTela() {
        setTitle("GlobalPrice - Gestão de Estoque");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Componentes da Tela
        add(new JLabel(" Nome do Produto:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel(" Preço de Custo (R$):"));
        txtPreco = new JTextField();
        add(txtPreco);

        add(new JLabel(" Quantidade:"));
        txtQtd = new JTextField();
        add(txtQtd);

        add(new JLabel(" Tipo de Mercado:"));
        chkImportado = new JCheckBox("Produto Importado (Aplica Taxa)");
        add(chkImportado);

        JButton btnSalvar = new JButton("Salvar no Sistema");
        add(new JLabel("")); // Espaço vazio
        add(btnSalvar);

        // Ação do Botão
        btnSalvar.addActionListener((ActionEvent e) -> {
            String resultado = controller.processarCadastro(
                    txtNome.getText(),
                    txtPreco.getText(),
                    txtQtd.getText(),
                    chkImportado.isSelected()
            );

            // Exibe o retorno (Sucesso ou Tratamento de Exceção)
            JOptionPane.showMessageDialog(this, resultado);

            // Limpa os campos após sucesso
            if(resultado.startsWith("Sucesso")) {
                txtNome.setText(""); txtPreco.setText(""); txtQtd.setText("");
            }
        });
    }

    // [REQUISITO] Correta execução do programa (Ponto de Entrada)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}