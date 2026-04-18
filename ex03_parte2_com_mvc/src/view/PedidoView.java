package view;

import model.Pedido;
import model.Produto;

public class PedidoView {

    public void mostrarPedido(Pedido p) {
        System.out.println("Data: " + p.data);
        System.out.println("PEDIDO: ");
        System.out.println("-----------------------");

        for(Produto prod : p.produtos){
            System.out.println(prod.exibir());
        }
        System.out.println("Total: " + p.total);
        System.out.println("Finalizado: " + p.finalizado);
        System.out.println("----------------------");
    }

    public void mostrarFaturamento(double valor) {
        System.out.println("Faturamento: R$ " + valor);
    }
}
