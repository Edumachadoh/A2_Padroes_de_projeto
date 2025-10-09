public class Cartao implements IPagamento{


     // o metodo processar() recebe o valor do pagamento via parâmetro e imprime no terminal a mensagem Processando cartao + o valor do pagamento
    // esse metodo deve ser implementado por Cartao, pois a classe Cartao implementa a classe IPagamento, e então 'sobrescreve' o metodo de IPagamento
    @Override
    public void processar(double valor) {
         System.out.println("Processando cartão: R$:" + valor);
    }
    
}
