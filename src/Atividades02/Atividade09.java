import java.util.Scanner;

public class Atividade09 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("VERIFICADOR DE NÚMERO POSITIVO, NEGATIVO OU ZERO");
        System.out.println("Digite um número para ser validado:");
        double numero = scanner.nextDouble();

        if(numero > 0) {
            System.out.println("O número " + numero + " é POSITIVO");
        } else if(numero < 0) {
            System.out.println("O número " + numero + " é NEGATIVO");
        } else {
            System.out.println("O número " + numero + " é ZERO");
        }
    }
}
