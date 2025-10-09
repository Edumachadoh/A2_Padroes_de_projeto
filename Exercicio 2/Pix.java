public class Pix implements IPagamento{


    // o metodo processar() recebe o valor do pagamento via parâmetro e imprime no terminal a mensagem Processando pix + o valor do pagamento
    // esse metodo deve ser implementado por Pix, pois a classe Pix implementa a classe IPagamento, e então 'sobrescreve' o metodo de IPagamento
    @Override
    public void processar(double valor) {
        System.out.println("Processando pix: R$:" + valor);
    }
    
}
