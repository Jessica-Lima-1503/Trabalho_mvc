package view;

import model.Emprestimo;

public class EmprestimoView {

    public void mostrar(Emprestimo e) {
        System.out.println("EMPRÉSTIMO");
        System.out.println("----------------------");
        System.out.println("Aluno: " + e.aluno.nome);
        System.out.println("Livro: " + e.livro.titulo);
        System.out.println("Devolvido: " + e.devolvido);
        System.out.println("----------------------");
    }
}
