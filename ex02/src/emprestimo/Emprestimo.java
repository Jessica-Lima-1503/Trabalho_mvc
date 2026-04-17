package emprestimo;

import aluno.Aluno;
import livro.Livro;

public class Emprestimo {
        Livro livro;
        Aluno aluno;
        boolean devolvido;

        public Emprestimo(Livro livro, Aluno aluno) {

            if(livro.quantidade <= 0) {
                System.out.println("Livro sem estoque!");
            } else {
                this.livro = livro;
                this.aluno = aluno;
                this.devolvido = false;

                livro.quantidade--; // diminui estoque
            }
        }

        public void devolver() {
            if(!devolvido) {
                devolvido = true;
                livro.quantidade++; // devolve pro estoque
            }
        }
}

