import model.*;
import controller.*;
import view.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("João", "99999");

        Horario h1 = new Horario("18h", 100);
        Horario h2 = new Horario("19h", 120);

        Aluguel aluguel = new Aluguel(c1, "16/04", Arrays.asList(h1, h2));

        AluguelController controller = new AluguelController();
        AluguelView view = new AluguelView();

        controller.criarAluguel(aluguel);

        for(Aluguel a : controller.buscarPorData("16/04")) {
            view.mostrarAluguel(a);
        }
    }
}