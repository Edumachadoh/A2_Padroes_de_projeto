public class Transportador {

    // atributo para guardar o estado do objeto de transporte atual
    private ITransporte transporteAtual;

   
    public void transportar(IFabricaTransporte fabrica) {

        // sysout para sinalizar que se iniciou o transporte
        System.out.println("Transporte iniciado de " + fabrica.getClass().getSimpleName());

        // criar e armazenar o transporte
        this.transporteAtual = fabrica.criar();
        
        // executar a primeira ação sobre o transporte recém-criado
        if (this.transporteAtual != null) {
            // se o transporteAtual ja estiver criado, ele faz o transporte
            this.transporteAtual.transportar();
        } else {
            // se o transporteAtual for diferente de nulo, ou seja, ainda não foi criado, então imprime no terminal o erro
            System.out.println("Falha ao criar o produto de transporte.");
        }
    }

   
    public void determinarValorEntrega() {
        // validação para garantir que transportar() já foi chamado antes, ou seja, não consigo determinar o valor da entrega de um transporte que ainda não existe.
        if (this.transporteAtual == null) {
            // se o transporteAtual for nullo ele mostra erro
            System.out.println("ERRO: É preciso chamar o método transportar() primeiro para iniciar um transporte.");
            return;
        }
        
        // caso o transporteAtual não for nulo ele determina o valor da entrega e imprime no terminal
        System.out.println("Custo: R$" + this.transporteAtual.determinarValorEntrega() + "\n-----------------------\n"); 
        
        
    }
    
    
}