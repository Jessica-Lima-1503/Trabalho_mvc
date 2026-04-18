package controller;
import model.Aluguel;
import java.util.ArrayList;
import java.util.List;

public class AluguelController {

    private List<Aluguel> lista = new ArrayList<>();

    public void criarAluguel(Aluguel aluguel) {
        lista.add(aluguel);
    }

    public List<Aluguel> buscarPorData(String data) {
        List<Aluguel> resultado = new ArrayList<>();

        for(Aluguel a : lista) {
            if(a.data.equals(data)) {
                resultado.add(a);
            }
        }

        return resultado;
    }
}
