import aluno.Aluno;
import emprestimo.Emprestimo;
import livro.Livro;

public class Main {
    public static void main(String[] args) {

        Livro l1 = new Livro("Java Básico", "João", 2);
        Aluno a1 = new Aluno("Maria");


        Emprestimo e1 = new Emprestimo(l1, a1);

        System.out.println("EMPRÉSTIMO");
        System.out.println("-------------------");
        System.out.println("Aluno: "+a1.nome);
        System.out.println("Livro: " + l1.titulo);
        System.out.println("Quantidade restante: " + l1.quantidade);


        e1.devolver();

        System.out.println("Após devolução:");
        System.out.println("Quantidade: " + l1.quantidade);
    }
}