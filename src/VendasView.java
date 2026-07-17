

// Criação da Classe Vendas descrito no btnVendas
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VendasView extends javax.swing.JFrame {  

    private DefaultTableModel modeloTabela;

    public VendasView() {  
        initComponents();
        setLocationRelativeTo(null);
        listarProdutosVendidos();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        tabelaVendas = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        lblTotalVendas = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabelaVendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Nome", "Valor", "Status"}
        ));
        jScrollPane1.setViewportView(tabelaVendas);

        lblTotalVendas.setText("R$ 0,00");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(layout.createParallelGroup()
            .addComponent(jScrollPane1)
            .addComponent(lblTotalVendas)
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
            .addComponent(jScrollPane1, 200, 200, 200)
            .addComponent(lblTotalVendas)
        );

        pack();
    }

    private void listarProdutosVendidos() {
        try {
            ProdutosDAO dao = new ProdutosDAO();
            List<ProdutosDTO> lista = dao.listarProdutosVendidos();

            modeloTabela = (DefaultTableModel) tabelaVendas.getModel();
            modeloTabela.setRowCount(0);

            double totalVendas = 0;

            if (lista != null && !lista.isEmpty()) {
                for (ProdutosDTO produto : lista) {
                    modeloTabela.addRow(new Object[]{
                        produto.getId(),
                        produto.getNome(),
                        String.format("R$ %.2f", produto.getValor()),
                        produto.getStatus()
                    });
                    totalVendas += produto.getValor();
                }
            }

            lblTotalVendas.setText(String.format("Total: R$ %.2f", totalVendas));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao listar produtos vendidos: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }

    // Variables declaration - do not modify
    private javax.swing.JLabel lblTotalVendas;
    private javax.swing.JTable tabelaVendas;
    private javax.swing.JScrollPane jScrollPane1;
  
}