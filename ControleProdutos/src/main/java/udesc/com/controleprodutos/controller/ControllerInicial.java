package udesc.com.controleprodutos.controller;

import udesc.com.controleprodutos.dao.DaoManterProduto;
import udesc.com.controleprodutos.view.ViewInicial;
import udesc.com.controleprodutos.view.ViewManterProduto;

public class ControllerInicial {

    private ViewInicial View;

    public ControllerInicial(ViewInicial view) {
        this.View = view;
        view.apresentar(true);
        this.addAcoes();
    }

    private void addAcoes() {
        this.View.addAcaoBtnManterProduto(e -> this.chamaTelaManterProduto());
        this.View.addAcaoBtnFazerPedido(e -> this.chamaTelaFazerPedido());
    }

    private void chamaTelaFazerPedido() {

    }

    private void chamaTelaManterProduto() {
        new ControllerManterProduto(new ViewManterProduto(), new DaoManterProduto());
        //this.View.apresentar(false);
    }

}
