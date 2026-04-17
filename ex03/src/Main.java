
import pedido.Pedido;
import produto.Produto;

import java.util.ArrayList;
import java.util.List;

        public class Main {
            public static void main(String[] args) {

                Produto p1 = new Produto("Hamburguer", "Carne e queijo", 15);
                Produto p2 = new Produto("Refrigerante", "Lata", 5);

                Pedido pedido = new Pedido("16/04");

                pedido.adicionarProduto(p1);
                pedido.adicionarProduto(p2);

                List<Pedido> lista = new ArrayList<>();
                lista.add(pedido);

                pedido.finalizarPedido();

                System.out.println("PEDIDO:   DATA: "+pedido.data);
                System.out.println("-----------------------------------------");
                System.out.println("=> "+p1.nome+" PREÇO: "+ p1.preco);
                System.out.println("=> "+p2.nome+" PREÇO: "+ p2.preco);
                System.out.println("Total do pedido: " + pedido.total);




                double faturamento = 0;

                for(Pedido p : lista) {
                    if(p.data.equals("16/04")) {
                        faturamento += p.total;
                    }
                }

                System.out.println("Faturamento do dia: "+pedido.data+" R$" + faturamento);
            }
        }