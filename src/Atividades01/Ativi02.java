public class Ativi02 {
    public static void main(String[] args) {
        String nome = "Matheus";
        Integer idade = 20;
        Double salarioBrutoMensal = 2000.00;
        Integer mesesTrabalhadosEmUmAno = 12;
        Integer quantidadeDeProdutosComprados = 25;
        Double gastoTotalEmProdutos = 500.00;
        Double salarioBrutoAnual = salarioBrutoMensal * mesesTrabalhadosEmUmAno;
        Double descontoAnualDeSalario = 2000.00;
        Double salarioAnualLiquido = salarioBrutoAnual - descontoAnualDeSalario;
        Double mediaDeGastoEmProdutos = gastoTotalEmProdutos / quantidadeDeProdutosComprados;
        String dadosPessoais = "Nome: " + nome + " | Salário Anual Líquido: " + salarioAnualLiquido;

        System.out.println("Dados Pessoais: " + dadosPessoais);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário Bruto - Mensal: " + salarioBrutoMensal);
        System.out.println("Meses Trabalhados em 1 ano: " + mesesTrabalhadosEmUmAno);
        System.out.println("Salário Bruto - Anual:  " + salarioBrutoAnual);
        System.out.println("Desconto Anual no Salário: " + descontoAnualDeSalario);
        System.out.println("Salário Anual Líquido: " +  salarioAnualLiquido);
        System.out.println("Quantidade de Produtos Comprados: " + quantidadeDeProdutosComprados);
        System.out.println("Gasto total em Produtos: " + gastoTotalEmProdutos);
        System.out.println("Media de Gasto em cada Produto: " + mediaDeGastoEmProdutos);

    }
}
