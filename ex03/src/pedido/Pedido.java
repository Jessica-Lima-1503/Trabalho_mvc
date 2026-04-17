package pedido;

import produto.Produto;

import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    public String data;
    List<Produto> produtos;
    public double total;
    boolean finalizado;

    public Pedido(String data) {
        this.data = data;
        this.produtos = new ArrayList<>();
        this.total = 0;
        this.finalizado = false;
    }

    public void adicionarProduto(Produto p) {
        produtos.add(p);
        total += p.preco;
    }

    public void finalizarPedido() {
        if(produtos.isEmpty()) {
            System.out.println("Pedido sem produtos!");
        } else {
            finalizado = true;
        }
    }
}
