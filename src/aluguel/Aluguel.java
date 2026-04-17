package aluguel;
import cliente.Cliente;
import horario.Horario;
import java.util.List;
import java.util.List;
public class Aluguel {
        Cliente cliente;
        String data;
        List<Horario> horarios;
        public double total;

        public Aluguel(Cliente cliente, String data, List<Horario> horarios) {
            this.cliente = cliente;
            this.data = data;
            this.horarios = horarios;

            calcularTotal();
        }

        void calcularTotal() {
            total = 0;

            for(Horario h : horarios) {
                if(h.ocupado) {
                    System.out.println("Horario já ocupado!");
                } else {
                    total += h.valor;
                    h.ocupado = true;
                }
            }
        }
}
