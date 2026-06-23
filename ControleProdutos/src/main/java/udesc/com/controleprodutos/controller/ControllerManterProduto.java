package udesc.com.controleprodutos.controller;

import udesc.com.controleprodutos.dao.DaoManterProduto;
import udesc.com.controleprodutos.exception.ExceptionValorInvalidoCampo;
import udesc.com.controleprodutos.model.ModelProduto;
import udesc.com.controleprodutos.view.ViewManterProduto;
import java.util.*;

public class ControllerManterProduto {

    private ViewManterProduto View;
    private DaoManterProduto Dao;

    public ControllerManterProduto(ViewManterProduto view, DaoManterProduto dao) {
        this.View = view;
        this.Dao = dao;
        this.View.apresentar(true);
        this.adicionaAcoes();
    }

    private void adicionaAcoes() {
        this.View.addAcaoBtnCadastrar(e -> processaCadastro());
        this.View.addAcaoBtnOrdenarAsc(e -> ordenarAscPreco());
        this.View.addAcaoBtnOrdenarDesc(e -> ordenarDescPreco());
        this.View.addAcaoBtnOrdenarAscNome(e -> ordenarAscNome());
        this.View.addAcaoBtnOrdenarDescNome(e -> ordenarDescNome());
    }

    private void ordenarAscNome() {
        Collections.sort(this.Dao.getProdutos());
        this.View.apresentaDados(this.Dao.getProdutos());
    }

    private void ordenarDescNome() {
        Collections.sort(this.Dao.getProdutos(), Collections.reverseOrder());
        this.View.apresentaDados(this.Dao.getProdutos());
    }

    private void ordenarDescPreco() {
        this.View.apresentaDados(this.Dao.getProdutosOrderDescPreco());
    }

    private void ordenarAscPreco() {
        this.View.apresentaDados(this.Dao.getProdutosOrderAscPreco());
    }

    private void processaCadastro() {
        try {
            ModelProduto produto = this.validaDados();
            if (this.Dao.salvarProduto(produto)) {
                this.apresentaDados();
                this.limpaCampos();
                this.View.apresentaMensagem("Produto cadastrado com sucesso!");
                return;
            }
            this.View.apresentaMensagem("Produto não cadastrado!");

        } catch (ExceptionValorInvalidoCampo ex) {
            this.View.apresentaMensagem(ex.getMessage());
        }
    }

    private void limpaCampos() {
        this.View.limparCampos();
    }

    private void apresentaDados() {
        this.View.apresentaDados(this.Dao.getProdutos());
    }

    private ModelProduto validaDados() throws ExceptionValorInvalidoCampo, NumberFormatException {
        String nome = this.View.getValueNomeProduto();
        if (nome.isEmpty()) {
            throw new ExceptionValorInvalidoCampo("Obrigatório informar o nome do Produto!");
        }
        String descricao = this.View.getValueDescricaoProduto();
        if (descricao.isEmpty()) {
            throw new ExceptionValorInvalidoCampo("Obrigatório informar a descrição do Produto");
        }
        String valor = this.View.getValuePrecoProduto();
        if (valor.isEmpty()) {
            throw new ExceptionValorInvalidoCampo("Obrigatório informar o preço do Produto");
        }
        try {
            Double preco = Double.parseDouble(valor);
            return new ModelProduto(nome, descricao, preco);
        } catch (NumberFormatException ex) {
            throw new ExceptionValorInvalidoCampo("Deve ser informado um preço válido para o Produto");
        }
    }
}
