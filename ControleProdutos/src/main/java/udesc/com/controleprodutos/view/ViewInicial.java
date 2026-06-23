/*
 * Created by JFormDesigner on Sat Jun 20 15:53:47 GMT-03:00 2026
 */

package udesc.com.controleprodutos.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.GroupLayout;
import javax.swing.border.*;
import java.awt.event.ActionListener;
import java.util.*;

/**
 * @author Vitor Hugo da Cunha
 */
public class ViewInicial extends JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewInicial.class.getName());

    /**
     * Creates new form ViewInicial
     */
    public ViewInicial() {
        initComponents();
    }

    public void apresentar(boolean apresenta) {
        this.setVisible(apresenta);

    }

    /**
     *
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new JLabel();
        btnRealizarPedido = new JButton();
        btnManterProdutos = new JButton();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("CONTROLE DE PRODUTOS");

        btnRealizarPedido.setFont(new Font("Segoe UI", 1, 14)); // NOI18N
        btnRealizarPedido.setText("Realizar Pedido");


        btnManterProdutos.setFont(new Font("Segoe UI", 1, 14)); // NOI18N
        btnManterProdutos.setText("Manter Produtos");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(28, 28, 28)
                                                .addComponent(jLabel1))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(44, 44, 44)
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                                        .addComponent(btnRealizarPedido, GroupLayout.PREFERRED_SIZE, 197, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(btnManterProdutos, GroupLayout.PREFERRED_SIZE, 197, GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(29, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(btnManterProdutos, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnRealizarPedido, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }

    public void addAcaoBtnManterProduto(ActionListener evt) {
        btnManterProdutos.addActionListener(evt);
    }

    public void addAcaoBtnFazerPedido(ActionListener evt) {
        btnRealizarPedido.addActionListener(evt);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new ViewInicial().setVisible(true));
    }

    private JButton btnManterProdutos;
    private JButton btnRealizarPedido;
    private JLabel jLabel1;
}
