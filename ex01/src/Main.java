import aluguel.Aluguel;
import cliente.Cliente;
import horario.Horario;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("Ana", "99999");

        Horario h1 = new Horario("18h", 100);
        Horario h2 = new Horario("19h", 120);

        Aluguel aluguel = new Aluguel(c1, "16/04", Arrays.asList(h1, h2));

        System.out.println("LOCAÇÃO");
        System.out.println("------------------");
        System.out.println("Cliente: " + c1.nome);
        System.out.println("Total à pagar: R$ " + aluguel.total);
    }
}