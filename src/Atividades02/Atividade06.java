import java.text.DecimalFormat;
import java.util.Scanner;

public class Atividade06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira a média final (0 até 10) do aluno para ser validada:");
        double media = scanner.nextDouble();

        if(media > 10 || media < 0) {
            System.out.println("Essa nota é inválida! Só é aceito notas de 0 até 10");
        } else if(media >= 7) {
            System.out.println("Aprovado!");
        } else if(media >=5) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }

    }
}
