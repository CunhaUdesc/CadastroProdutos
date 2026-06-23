package udesc.com.controleprodutos.dao;

import udesc.com.controleprodutos.model.ModelProduto;
import java.util.*;

public class DaoManterProduto {

    private static List<ModelProduto> produtos;
    private static Map<Integer, String> mapProdutos;

    public DaoManterProduto() {
        this.produtos = new ArrayList<>();
        this.mapProdutos = new HashMap<>();
    }

    public boolean salvarProduto(ModelProduto produto) {
        return this.getProdutos().add(produto);
    }

    public List<ModelProduto> getProdutos() {
        return this.produtos;
    }

    public List<ModelProduto> getProdutosOrderDescPreco() {
        this.getProdutos().sort(
                Comparator.comparing(ModelProduto::getPreco).reversed()
        );
        return this.getProdutos();
    }

    public List<ModelProduto> getProdutosOrderAscPreco() {
        this.getProdutos().sort(
                Comparator.comparing(ModelProduto::getPreco)
        );
        return this.getProdutos();
    }
}
