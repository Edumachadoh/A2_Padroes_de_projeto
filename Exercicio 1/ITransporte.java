public interface ITransporte {

    // a interface ITransporte tem dois métodos: transportar() do tipo void que retorna uma mensagem e determinarValorEntrega() do tipo double que retorna um valor double
    // são metodos separados, pois o transportador pode escolher se quer transportar, ou se quer transportar e então determinar o valor da entrega
    void transportar();

    double determinarValorEntrega();
}
