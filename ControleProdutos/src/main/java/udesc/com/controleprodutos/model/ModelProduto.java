package udesc.com.controleprodutos.model;

import org.springframework.ui.Model;

import java.util.Objects;

public class ModelProduto implements Comparable<ModelProduto> {

    private static int geradorCodigo = 0;
    private int codigo;
    private String nome;
    private String descricao;
    private double preco;

    public ModelProduto(String nome, String descricao, Double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;

        this.codigo = this.geradorCodigo++;
    }
    @Override
    public int hashCode() {
        return Objects.hash(nome, preco);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        ModelProduto outro = (ModelProduto) obj;
        return this.getNome().equals(outro.getNome()) && this.getPreco() == outro.getPreco();
    }

    @Override
    public int compareTo(ModelProduto prod) {
        return this.getNome().compareTo(prod.getNome());
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
