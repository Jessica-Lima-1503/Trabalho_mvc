package cliente;

public class Cliente {
        public String nome;
        String telefone;

        public Cliente(String nome, String telefone) {
            if(nome.isEmpty()) {
                System.out.println("Nome inválido!");
            }
            this.nome = nome;
            this.telefone = telefone;
        }
}

