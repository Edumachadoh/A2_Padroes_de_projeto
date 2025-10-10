// classe abstrata que serve como 'base' para todos os decoradores
// implementa os metodos de IRelatorio 
public abstract class Decorator implements IRelatorio {
    // protected permite acessar a variavel dentro de Decorator e em suas classes filhas
    // atributo que permite "empilhar" grafico, estatistica de faturamento e exportar pdf
    protected IRelatorio relatorio;

    // construtor que passa o que deve ser empilhado
    public Decorator(IRelatorio relatorio) {
        // guarda o objeto recebido
        this.relatorio = relatorio;
    }
}
