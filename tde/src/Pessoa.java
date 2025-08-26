public class Pessoa {
    private String nome;
    private int idade;
    private String profissao;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, String profissao) {
        this.nome = nome;
        this.profissao = profissao;
    }

    public String getNome() {
        return nome;
    }
}
