import java.util.Scanner;

public class Atividade03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor e eu vou dizer se ele é ÍMPAR ou PAR");
        int numero = scanner.nextInt();
        int resto = numero % 2;

        if(resto == 0){
            System.out.println("O número "+ numero +" um número PAR");
        } else {
            System.out.println("O número "+ numero +" um número ÍMPAR");
        }

    }
}
