public class FabricaMaritimo implements IFabricaTransporte{

     // como FabricaMaritimo implementa IFabricaTransporte ela obrigatoriamente deve ter o metodo criar() da classe IFabricaTransporte
    // a função sobrescreve a função criar() de IFabricaTransporte
    // a função cria (retorna) uma modalidade de transporte, nesse caso a maritimo
    @Override
    public ITransporte criar() {
        return new Maritimo();
    }
    
}
