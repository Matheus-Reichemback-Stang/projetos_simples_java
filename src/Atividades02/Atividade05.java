import java.util.Scanner;

public class Atividade05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número de 1 (segunda-feira) até 7 (domingo)");
        int diaDaSemana = scanner.nextInt();

        switch (diaDaSemana) {
            case 1:
                System.out.println("É Segunda-feira!");
                break;
            case 2:
                System.out.println("É Terça-feira!");
                break;
            case 3:
                System.out.println("É Quarta-feira!");
                break;
            case 4:
                System.out.println("É Quinta-feira!");
                break;
            case 5:
                System.out.println("É Sexta-feira!");
                break;
            case 6:
                System.out.println("É Sábado!");
                break;
            case 7:
                System.out.println("É Domingo!");
                break;
            default:
                System.out.println("Esse valor é inválido! Reinicie o programa.");
        }
    }
}
