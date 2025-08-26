import java.util.Scanner;

public class Atividade08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CLASSIFICADOR DE TEMPERATURA");
        System.out.println("Digite o temperatura em Celsius:");
        double celsius = scanner.nextDouble();

        if(celsius > 30) {
            System.out.println("Quente");
        } else if(celsius >= 15){
            System.out.println("Agradável");
        } else {
            System.out.println("Frio");
        }
    }
}
