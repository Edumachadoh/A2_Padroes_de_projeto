public class FabricaTerrestre implements IFabricaTransporte{

    @Override
    public ITransporte criar() {
        return new Terrestre();
    }
    
}
