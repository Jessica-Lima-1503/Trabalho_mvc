package model;
import java.util.List;
public class Aluguel {
    public Cliente cliente;
    public String data;
    public List<Horario> horarios;
    public double total;

    public Aluguel(Cliente cliente, String data, List<Horario> horarios) {
        this.cliente = cliente;
        this.data = data;
        this.horarios = horarios;
        calcularTotal();
    }

    private void calcularTotal() {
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
