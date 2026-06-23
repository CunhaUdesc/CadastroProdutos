package udesc.com.controleprodutos.view;

import udesc.com.controleprodutos.model.ModelProduto;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.*;

public class ViewManterProduto extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewManterProduto.class.getName());

    public void apresentar(boolean apresenta) {
        this.setVisible(apresenta);
    }

    public void addAcaoBtnOrdenarDescNome(ActionListener evt) {
        this.btnOrderNomeDesc.addActionListener(evt);
    }

    public void addAcaoBtnOrdenarAscNome(ActionListener evt) {
        this.btnOrderNomeAsc.addActionListener(evt);
    }

    public void addAcaoBtnCadastrar(ActionListener evt) {
        this.btnCadastrar.addActionListener(evt);
    }

    public void addAcaoBtnOrdenarDesc(ActionListener evt) {
        this.btnOrderDesc.addActionListener(evt);
    }

    public void addAcaoBtnOrdenarAsc(ActionListener evt) {
        this.btnOrderAsc.addActionListener(evt);
    }

    public void apresentaMensagem(String msg) {
        JOptionPane.showMessageDialog(null, msg);
    }

    public String getValueNomeProduto() {
        return txtNomeProduto.getText();
    }

    public String getValueDescricaoProduto() {
        return txtDescricaoProduto.getText();
    }

    public String getValuePrecoProduto() {
        return txtPrecoProduto.getText();
    }

    public void limparCampos() {
        txtNomeProduto.setText("");
        txtDescricaoProduto.setText("");
        txtPrecoProduto.setText("");
    }

    public void apresentaDados(List<ModelProduto> produtos) {
        String listaAtual = "";
        for (ModelProduto prod : produtos) {
            listaAtual += prod.getCodigo() + " - " + prod.getNome() + " - " + prod.getDescricao() + " - " + prod.getPreco() + "\n";
        }
        txaLista.setText(listaAtual);
    }

    /**
     * Creates new form ViewManterProduto
     */
    public ViewManterProduto() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new JLabel();
        jLabel1 = new JLabel();
        txtNomeProduto = new JTextField();
        jLabel2 = new JLabel();
        txtDescricaoProduto = new JTextField();
        jLabel3 = new JLabel();
        txtPrecoProduto = new JTextField();
        btnCadastrar = new JButton();
        btnOrderAsc = new JButton();
        btnOrderDesc = new JButton();
        btnOrderNomeAsc = new JButton();
        btnOrderNomeDesc = new JButton();
        jScrollPane1 = new JScrollPane();
        txaLista = new JTextArea();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setText("Manter Produtos");

        jLabel1.setText("Nome do Produto");

        jLabel2.setText("Descrição");

        jLabel3.setText("Preço");

        btnCadastrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCadastrar.setText("Cadastrar Produto");

        btnOrderAsc.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnOrderAsc.setText("ASC Preço");

        btnOrderDesc.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnOrderDesc.setText("DSC Preço");

        btnOrderNomeAsc.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnOrderNomeAsc.setText("ASC Nome");

        btnOrderNomeDesc.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnOrderNomeDesc.setText("DESC Nome");

        txaLista.setColumns(20);
        txaLista.setRows(5);
        jScrollPane1.setViewportView(txaLista);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(txtPrecoProduto)
                                        .addComponent(jLabel2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel3, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 144, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtNomeProduto, GroupLayout.Alignment.LEADING)
                                        .addComponent(txtDescricaoProduto, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE)
                                        .addComponent(btnCadastrar, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(btnOrderAsc, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                                        .addComponent(btnOrderDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                                .addContainerGap())
                        .addGroup(layout.createSequentialGroup()
                                .addGap(215, 215, 215)
                                .addComponent(lblTitulo)
                                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnOrderNomeAsc, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnOrderNomeDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtNomeProduto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel2)
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtDescricaoProduto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel3)
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtPrecoProduto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnCadastrar)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(btnOrderAsc)
                                                        .addComponent(btnOrderDesc)))
                                        .addComponent(jScrollPane1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnOrderNomeAsc)
                                        .addComponent(btnOrderNomeDesc))
                                .addContainerGap(16, Short.MAX_VALUE))
        );
        pack();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    }

    private JButton btnOrderAsc;
    private JButton btnOrderDesc;
    private JButton btnCadastrar;
    private JButton btnOrderNomeAsc;
    private JButton btnOrderNomeDesc;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JScrollPane jScrollPane1;
    private JLabel lblTitulo;
    private JTextArea txaLista;
    private JTextField txtDescricaoProduto;
    private JTextField txtNomeProduto;
    private JTextField txtPrecoProduto;
}
