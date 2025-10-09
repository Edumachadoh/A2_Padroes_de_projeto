public class Maritimo implements ITransporte{
    // como Maritimo 'implements ITransporte', essa classe deve conter os metodos de ITransporte e sobrescreve-los por meio de @Override
    // os atributos da classe Maritimo
    // do tipo private ou seja, não podem ser acessados de fora da classe Maritimo diretamente
    private String nome;
    private String carga;
    private double milhas;

    // o metodo transportar() por opção minha determinar o valor dos atributos no método utilizando this+'nome do atributo'
    @Override
    public void transportar() {
        this.nome = "Barco";
        this.carga = "10kg de tilápia";
        this.milhas = 100;
        // imprime no terminal o valor dos atributos  
        System.out.println("Nome: " + this.nome + "\nCarga: "   + this.carga + "\nMilhas: " + this.milhas);
        
    }

    // o metodo determinarValorEntrega() recebe o valor do atributo 'milhas', realiza um cálculo em cima dele e retorna o seu resultado
    @Override
    public double determinarValorEntrega() {
        return this.milhas * 100;
    }
    
}
