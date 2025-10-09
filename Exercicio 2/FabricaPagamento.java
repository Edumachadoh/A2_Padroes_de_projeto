public class FabricaPagamento {
    public static IPagamento criar(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao": return new Cartao();
            case "boleto": return new Boleto();
            case "pix": return new Pix();
            default: throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}
