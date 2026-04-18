import model.*;
import controller.*;
import view.*;

public class Main {
    public static void main(String[] args) {

        Livro livro = new Livro("Java Básico", "João", 2);
        Aluno aluno = new Aluno("Maria");

        Emprestimo e1 = new Emprestimo(livro, aluno);

        EmprestimoController controller = new EmprestimoController();
        EmprestimoView view = new EmprestimoView();

        controller.adicionar(e1);

        for(Emprestimo e : controller.emprestimosAtivos()) {
            view.mostrar(e);
        }

        e1.devolver();
        System.out.println("Após devolução:");
        System.out.println("Quantidade: " + livro.quantidade);

        for(Emprestimo e : controller.emprestimosAtivos()) {
            view.mostrar(e);
        }
    }
}