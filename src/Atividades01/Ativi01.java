public class Ativi01 {
    public static void main(String[] args) {
        Integer idade1 = 20;
        Integer idade2 = 20;
        Double altura = 1.94;
        String nome = "Matheus";
        Boolean ehEstudade = true;
        Integer somaDeIdades = idade1 + idade2;
        Double alturaDobrada = altura * 2;
        String saudacaoComNome = "Olá " + nome;

        System.out.println("Idade1: " + idade1);
        System.out.println("Idade2: " + idade2);
        System.out.println("Altura: " + altura);
        System.out.println("Nome: " + nome);
        System.out.println("É Estudante?: " + ehEstudade);
        System.out.println("Soma de Idades: " + somaDeIdades);
        System.out.println("Altura Dobrada: " + alturaDobrada);
        System.out.println(saudacaoComNome);
    }
}
