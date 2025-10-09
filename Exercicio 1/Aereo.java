public class Aereo implements ITransporte {
     // como Aereo 'implements ITransporte', essa classe deve conter os metodos de ITransporte e sobrescreve-los por meio de @Override
    // os atributos da classe Aereo
    // do tipo private ou seja, não podem ser acessados de fora da classe Aereo diretamente
    private String nome;
    private String carga;
    private double peso;

     // o metodo transportar() por opção minha determinar o valor dos atributos no método utilizando this+'nome do atributo'
    @Override
    public void transportar() {
        this.nome = "Boeing";
        this.carga = "1 tonelada de picanha de gado";
        this.peso = 1000;

        // imprime no terminal o valor dos atributos  
        System.out.println("Nome: " + this.nome + "\nCarga: "   + this.carga + "\nPeso: " + this.peso);
    }

    // o metodo determinarValorEntrega() recebe o valor do atributo 'milhas', realiza um cálculo em cima dele e retorna o seu resultado
    @Override
    public double determinarValorEntrega() {
        return this.peso * 400;
    }
    
}
