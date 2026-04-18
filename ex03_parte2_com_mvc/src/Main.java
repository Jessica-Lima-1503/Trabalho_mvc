import model.*;
import controller.*;
import view.*;

public class Main {
    public static void main(String[] args) {

        Produto p1 = new Produto("Hamburguer", "Carne", 15);
        Produto p2 = new Produto("Refrigerante", "Lata", 5);

        Pedido pedido = new Pedido("16/04");

        pedido.adicionarProduto(p1);
        pedido.adicionarProduto(p2);

        pedido.finalizarPedido();

        PedidoController controller = new PedidoController();
        PedidoView view = new PedidoView();

        controller.adicionar(pedido);

        for(Pedido p : controller.buscarPorData("16/04")) {
            view.mostrarPedido(p);
        }

        double faturamento = controller.calcularFaturamento("16/04");
        view.mostrarFaturamento(faturamento);
    }
}