public class FabricaPagamento {
     // a classe fabrica cria um IPagamento
    public static IPagamento criar(String tipo) {
        
        // o metodo criar recebe uma string como parãmetro e dependendo da resposta já cria um objeto do pagamento desejado
        // é uma fábrica mais simplificada em comparação a do exercício 1 que eu (Edu) fiz, mas também funciona

        // transforma as letras de tipo em minusculo
        switch (tipo.toLowerCase()) {
            case "cartao": return new Cartao();
            case "boleto": return new Boleto();
            case "pix": return new Pix();
            default: throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}
