public class Boleto implements IPagamento{


     // o metodo processar() recebe o valor do pagamento via parâmetro e imprime no terminal a mensagem Processando boleto + o valor do pagamento
    // esse metodo deve ser implementado por Boleto, pois a classe Boleto implementa a classe IPagamento, e então 'sobrescreve' o metodo de IPagamento
    @Override
    public void processar(double valor) {
         System.out.println("Processando boleto: R$:" + valor);
    }
    
}
