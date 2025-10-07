public class Transportador {
    public void transportar(IFabricaTransporte fabrica) {
        fabrica.criar().Transportar();
    }

     public void determinarValorEntrega(IFabricaTransporte fabrica) {
        fabrica.criar().DeterminarValorEntrega();
    }

    
}
