public class FabricaAereo implements IFabricaTransporte{

    // como FabricaAereo implementa IFabricaTransporte ela obrigatoriamente deve ter o metodo criar() da classe IFabricaTransporte
    // a função sobrescreve a função criar() de IFabricaTransporte
    // a função cria (retorna) uma modalidade de transporte, nesse caso a aerea
    @Override
    public ITransporte criar() {
        return new Aereo();
    }
    
}
