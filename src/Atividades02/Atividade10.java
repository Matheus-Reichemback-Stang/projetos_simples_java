import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat moedaReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("Digite o valor total da compra: ");
        double valorTotal = scanner.nextDouble();
        double valorTotalComDesconto;
        if(valorTotal > 500) {
            valorTotalComDesconto = valorTotal - (valorTotal * 0.2);
            System.out.println("Valor Original: " + moedaReal.format(valorTotal));
            System.out.println("Desconto de 20%: " + moedaReal.format(valorTotal * 0.2));
            System.out.println("Valor Final: " + moedaReal.format(valorTotalComDesconto));
        } else if(valorTotal >= 200) {
            valorTotalComDesconto = valorTotal - (valorTotal * 0.1);
            System.out.println("Valor Original: " + moedaReal.format(valorTotal));
            System.out.println("Desconto de 10%: " + moedaReal.format(valorTotal * 0.1));
            System.out.println("Valor Final: " + moedaReal.format(valorTotalComDesconto));
        } else if(valorTotal >= 100) {
            valorTotalComDesconto = valorTotal - (valorTotal * 0.05);
            System.out.println("Valor Original: " + moedaReal.format(valorTotal));
            System.out.println("Desconto de 5%: " + moedaReal.format(valorTotal * 0.05));
            System.out.println("Valor Final: " + moedaReal.format(valorTotalComDesconto));
        } else {
            System.out.println("Valor Original: " + moedaReal.format(valorTotal));
            System.out.println("Não houve Desconto");
            System.out.println("Valor Final: " + moedaReal.format(valorTotal));
        }
    }
}
