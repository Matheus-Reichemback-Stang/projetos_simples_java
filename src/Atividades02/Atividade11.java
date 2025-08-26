import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Atividade11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat moedaReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("Digite o SALÁRIO BRUTO do funcionário:");
        double salarioBruto = scanner.nextDouble();

        System.out.println("Digite QUANTOS ANOS o funcionário já trabalhou:");
        int anosDeTrabalho = scanner.nextInt();

        // Aplicando Bônus
        int taxaDeBonus = 0;
        double bonus = 0;
        if(anosDeTrabalho > 10) {
            taxaDeBonus = 10;
            bonus = (salarioBruto * taxaDeBonus) / 100;
            salarioBruto = salarioBruto + bonus;
        } else if (anosDeTrabalho >= 5) {
            taxaDeBonus = 5;
            bonus = (salarioBruto * taxaDeBonus) / 100;
            salarioBruto = salarioBruto + bonus;
        }

        // Aplicando Desconto de Impostos de salário bruto (já com bônus)
        int taxaDeImposto = 10;
        double imposto = (salarioBruto * taxaDeImposto) / 100;
        double salarioLiquido;
        if(salarioBruto >= 5000) {
            taxaDeImposto = 27;
            imposto = (salarioBruto * taxaDeImposto) / 100;
            salarioLiquido =  salarioBruto - imposto;
        } else if (salarioBruto >= 3000) {
            taxaDeImposto = 18;
            imposto = (salarioBruto * taxaDeImposto) / 100;
            salarioLiquido = salarioBruto - imposto;
        } else {
            salarioLiquido = salarioBruto - imposto;
        }

        System.out.println("Salário Bruto: " + moedaReal.format(salarioBruto));
        System.out.println("Taxa de Bonus: " +  taxaDeBonus + "%");
        System.out.println("Bonus: " + moedaReal.format(bonus));
        System.out.println("Taxa de Imposto: " +  taxaDeImposto + "%");
        System.out.println("Imposto: " + moedaReal.format(imposto));
        System.out.println("Salário Líquido: " +  moedaReal.format(salarioLiquido));


    }
}
