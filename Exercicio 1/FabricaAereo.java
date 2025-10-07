public class FabricaAereo implements IFabricaTransporte{

    @Override
    public ITransporte criar() {
        return new Aereo();
    }
    
}
