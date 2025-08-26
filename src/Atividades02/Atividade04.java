import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome = "usuario123";
        String senha = "senha123";

        System.out.println("Digite o nome do usuário: ");
        String nomeDigitado =  scanner.next();

        System.out.println("Digite a senha correta: ");
        String senhaDigitada = scanner.next();

        if(nomeDigitado.equals(nome) && senhaDigitada.equals(senha)) {
            System.out.println("Sucesso no Login!");
        } else {
            System.out.println("Falha no Login! USUÁRIO ou/e SENHA inválido(s).");
        }
    }
}
