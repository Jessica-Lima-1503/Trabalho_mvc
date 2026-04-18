package view;

import model.Aluguel;

public class AluguelView {

    public void mostrarAluguel(Aluguel aluguel) {
        System.out.println("LOCAÇÃO");
        System.out.println("----------------");
        System.out.println("Cliente: " + aluguel.cliente.nome);
        System.out.println("Data: " + aluguel.data);
        System.out.println("Total à pagar: R$ " + aluguel.total);
    }
}
