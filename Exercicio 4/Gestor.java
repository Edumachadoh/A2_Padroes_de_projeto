public class Gestor {
    public static void main(String[] args) {
        // cria o objeto concreto do tipo Vendas
        Vendas relatorioVendasV1 = new Vendas();

        // adiciona vendas ao atributo listaVendas por meio do metodo adicionarVenda()
        relatorioVendasV1.adicionarVenda("100x Latas de Coca-Cola");
        relatorioVendasV1.adicionarVenda("50x Garrafas de Fanta");
        relatorioVendasV1.adicionarVenda("200x Garrafas de Água");

        // Imprime os itens adicionados
        System.out.println("Itens adicionados a lista de vendas: " + relatorioVendasV1.listaVendas);

        // cria um relatorioDecorado do tipo da interface IRelatorio, pois assim é possível adicionar os Decorators
        // atribui a esse objeto o relatorio concreto do tipo Vendas
        IRelatorio relatorio = relatorioVendasV1;

        // imprimir o nome do relatorio decorado
        System.out.println("Relatorio de vendas: " + relatorio.nome());

        // 1 Decorar: decorar o relatorio atribuindo a ele um EstatisticaFaturamento, que atribui a ele mesmo o novo objeto decorado
        relatorio = new EstatisticaFaturamento(relatorio);
        System.out.println(relatorio.nome());

        // 2 Decorar: decorar o relatorio atribuindo a ele um ExportarPDF, que atribui a ele mesmo o novo objeto decorado
        relatorio = new ExportarPDF(relatorio);
        System.out.println(relatorio.nome());

        // 3 Decorar: decorar o relatorio atribuindo a ele um Grafico, que atribui a ele mesmo o novo objeto decorado
        relatorio = new Grafico(relatorio);
        System.out.println(relatorio.nome());
    }
}
