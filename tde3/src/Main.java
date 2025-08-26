import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome: ");
        String nome = scanner.nextLine();
        System.out.println("Digite a profissao: ");
        String profissao = scanner.nextLine();
        System.out.println("Digite a idade: ");
        int idade = scanner.nextInt();

        Pessoa pessoa = new Pessoa(nome, profissao, idade);

        System.out.println(pessoa);
    }
}
