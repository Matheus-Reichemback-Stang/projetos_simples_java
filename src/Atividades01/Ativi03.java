import java.text.NumberFormat;
import java.util.Locale;

public class Ativi03 {
    public static void main(String[] args) {
        // Formato de Moeda - Deixa a moeda como real
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        String nomeDoProduto = "Caixa de Cereal";
        Double precoUnitario = 20.00;
        Integer quantidadeDeProdutos = 3;
        Double taxaDeImpostoPorProduto = 0.1;
        Double margemDeLucro = 0.3;
        Double valorTotalSemImpostos = precoUnitario * quantidadeDeProdutos;
        Double valorTotalComImpostos = (precoUnitario + (precoUnitario * taxaDeImpostoPorProduto)) * quantidadeDeProdutos;
        Double valorTotalPagoNosImpostosAplicados =  valorTotalComImpostos - valorTotalSemImpostos;
        Double precoDeVendaPorProduto = precoUnitario + (precoUnitario * taxaDeImpostoPorProduto ) + (precoUnitario * margemDeLucro);
        Double precoFinal = precoDeVendaPorProduto * quantidadeDeProdutos;



        System.out.println("Produto: " + nomeDoProduto);
        // S/I - Sem Imposto | S/L - Sem Margem de Lucro
        System.out.println("Preço Unitário(S/I & S/L) " + formatoMoeda.format(precoUnitario));
        System.out.println("Preço Unitário " +  formatoMoeda.format(precoDeVendaPorProduto));
        System.out.println("Quantidade de Produtos: " + quantidadeDeProdutos);
        System.out.println("Taxa de Imposto por Produto: " + taxaDeImpostoPorProduto);
        System.out.println("Margem de Lucro: " + margemDeLucro);
        System.out.println("Valor total (S/I & S/L): " +  formatoMoeda.format(valorTotalSemImpostos));
        System.out.println("Valor total com Imposto (S/L): " + formatoMoeda.format(valorTotalComImpostos));
        System.out.println("Valor de Impostos pagos: " + formatoMoeda.format(valorTotalPagoNosImpostosAplicados));
        System.out.println("Preço Final: " + formatoMoeda.format( precoFinal));
    }
}
