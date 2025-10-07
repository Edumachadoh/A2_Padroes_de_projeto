public class FabricaMaritimo implements IFabricaTransporte{

    @Override
    public ITransporte criar() {
        return new Maritimo();
    }
    
}
