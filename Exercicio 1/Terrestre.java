public class Terrestre implements ITransporte{
    // como Terrestre 'implements ITransporte', essa classe deve conter os metodos de ITransporte e sobrescreve-los por meio de @Override
    // os atributos da classe Terrestre
    // do tipo private ou seja, não podem ser acessados de fora da classe Terrestre diretamente
    private String nome;
    private String carga;
    private double distancia;

    // o metodo transportar() por opção minha determinar o valor dos atributos no método utilizando this+'nome do atributo'
    @Override
    public void transportar() {
        this.nome = "Celta";
        this.carga = "100L de guaraná";
        this.distancia = 270;

    // imprime no terminal o valor dos atributos  
        System.out.println("Nome: " + this.nome + "\nCarga: "   + this.carga + "\nDistancia: " + this.distancia);
    }

    // o metodo determinarValorEntrega() recebe o valor do atributo 'milhas', realiza um cálculo em cima dele e retorna o seu resultado
    @Override
    public double determinarValorEntrega() {
        return this.distancia * 5.5;
    }
    
}
