package controller;

import model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoController {

    private List<Emprestimo> lista = new ArrayList<>();

    public void adicionar(Emprestimo e) {
        lista.add(e);
    }

    public List<Emprestimo> emprestimosAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();

        for(Emprestimo e : lista) {
            if(!e.devolvido) {
                ativos.add(e);
            }
        }

        return ativos;
    }
}
