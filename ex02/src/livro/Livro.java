package livro;

public class Livro {
        public String titulo;
        String autor;
        public int quantidade;

        public Livro(String titulo, String autor, int quantidade) {
            if(titulo.isEmpty()) {
                System.out.println("Título inválido!");
            }

            if(quantidade < 0) {
                System.out.println("Quantidade inválida!");
            }

            this.titulo = titulo;
            this.autor = autor;
            this.quantidade = quantidade;
        }
}

