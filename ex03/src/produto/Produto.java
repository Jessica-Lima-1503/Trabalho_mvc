package produto;

public class Produto {
    public String nome;
    String descricao;
    public double preco;

    public Produto(String nome, String descricao, double preco) {

        if(nome.isEmpty()) {
            System.out.println("Nome inválido!");
        }

        if(preco < 0) {
            System.out.println("Preço inválido!");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }
}
