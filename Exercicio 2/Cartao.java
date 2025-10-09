public class Cartao implements IPagamento{

    @Override
    public void processar(double valor) {
         System.out.println("Processando cartão: R$:" + valor);
    }
    
}
