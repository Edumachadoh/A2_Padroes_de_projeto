public class FabricaTerrestre implements IFabricaTransporte{

    // como FabricaTerrestre implementa IFabricaTransporte ela obrigatoriamente deve ter o metodo criar() da classe IFabricaTransporte
    // a função sobrescreve a função criar() de IFabricaTransporte
    // a função cria (retorna) uma modalidade de transporte, nesse caso a terrestre
    @Override
    public ITransporte criar() {
        return new Terrestre();
    }
    
}
