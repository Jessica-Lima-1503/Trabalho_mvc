package controller;

import model.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoController {

    private List<Pedido> lista = new ArrayList<>();

    public void adicionar(Pedido pedido) {
        lista.add(pedido);
    }

    public List<Pedido> buscarPorData(String data) {
        List<Pedido> resultado = new ArrayList<>();

        for(Pedido p : lista) {
            if(p.data.equals(data)) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    public double calcularFaturamento(String data) {
        double total = 0;

        for(Pedido p : lista) {
            if(p.data.equals(data)) {
                total += p.total;
            }
        }

        return total;
    }
}
