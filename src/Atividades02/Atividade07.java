import java.text.DecimalFormat;
import java.util.Scanner;

public class Atividade07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("CALCULADORA SIMPLES");
        System.out.println("Digite o primeiro número:");
        double primeiroNumero = scanner.nextDouble();
        System.out.println("Digite o segundo número:");
        double segundoNumero = scanner.nextDouble();

        System.out.println("Escolha o tipo de operação desejada:");
        System.out.println("1 - Adição (+)");
        System.out.println("2 - Subtração (-)");
        System.out.println("3 - Multiplicação (*)");
        System.out.println("4 - Divisão (/)");
        int numeroDeOperacao =  scanner.nextInt();

        double resultado;

        switch(numeroDeOperacao) {
            case 1:
                resultado  = primeiroNumero + segundoNumero;
                System.out.println("Resultado da Adição: " + df.format(resultado));
            break;
            case 2:
                resultado =  primeiroNumero - segundoNumero;
                System.out.println("Resultado da Subtracao: " + df.format(resultado));
            break;
            case 3:
                resultado =  primeiroNumero * segundoNumero;
                System.out.println("Resultado da Multiplicacao: " + df.format(resultado));
            break;
            case 4:
                resultado =  primeiroNumero / segundoNumero;
                System.out.println("Resultado da Divisao: " + df.format(resultado));
            break;
            default:
                System.out.println("A Operação escolhida é inválida! Reinicie o programa.");
        }
    }
}
