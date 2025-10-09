public class PlataformaPagamento {
    // atributo que armazena o tipo de pagamento, que é uma String, e somente pode ser acessada via metodos de dentro da classe
    private String tipoPagamento;

    // ao criar a plataforma de pagamento via método construtor o tipo de pagamento vem via parâmetro, e é armazenado na variável da classe
    public PlataformaPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    
    public void processarPagamento(double valor) {
        // cria um pagamento que recebe o resultado do metodo criar da fabrica de pagamento, essa fabrica já retorna o tipo específico de pagamento pois no parâmetro do método criar é inserido o valor do atributo tipoPagamento
        IPagamento pagamento = FabricaPagamento.criar(tipoPagamento);
        // o pagamento é processado, por meio do método processar()
        pagamento.processar(valor);
    }
}
