public class Main {
    public static void main(String[] args) {
        // foram criados tres "transportadores", um para cada modalidade, sendo Maritimo, Aereo e Terrestre

        // 1 Etapa: cria-se um transportador do tipo transportador
        Transportador Wellington = new Transportador();

        // 2 Etapa: pegar o transportador e acionar o método transportar(), 
        //para ele iniciar o transporte da carga, e o parâmetro que é a fabrica da modalidade desejada, nesse exemplo foi a Aerea
        Wellington.transportar(new FabricaAereo());
        
        // 3 Etapa: chamar o metodo determinarValorEntrega() que não aceita parâmetro, pois a regra de cálculo do valor da entrega está definido na classe
        Wellington.determinarValorEntrega();

        // o mesmo processo vale para as outras modalidades

        Transportador Josias = new Transportador();
        Josias.transportar(new FabricaMaritimo());
        Josias.determinarValorEntrega();
        
        Transportador Pablo = new Transportador();
        Pablo.transportar(new FabricaTerrestre());
        Pablo.determinarValorEntrega();
    }
}
