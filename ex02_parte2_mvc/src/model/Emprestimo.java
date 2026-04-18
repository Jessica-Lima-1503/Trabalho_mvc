package model;

public class Emprestimo {
    public Livro livro;
    public Aluno aluno;
    public boolean devolvido;

    public Emprestimo(Livro livro, Aluno aluno) {

        if(livro.quantidade <= 0) {
            System.out.println("Livro sem estoque!");
        } else {
            this.livro = livro;
            this.aluno = aluno;
            this.devolvido = false;

            livro.quantidade--;
        }
    }

    public void devolver() {
        if(!devolvido) {
            devolvido = true;
            livro.quantidade++;
        }
    }
}
