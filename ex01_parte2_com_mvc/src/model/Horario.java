package model;
public class Horario {
    public String hora;
    public double valor;
    public boolean ocupado;

    public Horario(String hora, double valor) {
        if(valor < 0) {
            System.out.println("Valor inválido!");
        }
        this.hora = hora;
        this.valor = valor;
        this.ocupado = false;
    }
}
