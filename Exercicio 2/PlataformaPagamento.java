public class PlataformaPagamento {
    private String tipoPagamento;

    public PlataformaPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    public void processarPagamento(double valor) {
        IPagamento processador = FabricaPagamento.criar(tipoPagamento);
        processador.processar(valor);
    }
}
