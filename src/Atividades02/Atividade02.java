import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite sua nota - (só vale de 0 a 10)");
        double nota = scanner.nextDouble();

        if(nota > 10 || nota < 0) {
            System.out.println("Essa nota é inválida");
        } else if(nota >= 9){
            System.out.println("Excelente");
        } else if(nota >= 7) {
            System.out.println("Bom");
        } else if(nota >= 5) {
            System.out.println("Satisfatório");
        } else {
            System.out.println("Insatifatório");
        }
    }
}
