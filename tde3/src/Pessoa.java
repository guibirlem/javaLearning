public class Pessoa {
    private String nome;
    private int idade;
    private String profissao;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, String profissao, int idade) {
        this.nome = nome;
        this.profissao = profissao;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getProfissao() {
        return profissao;
    }

    @Override
    public String toString() {
        return "PESSOA: " + nome + ", " + idade + ", " + profissao;
    }
}
