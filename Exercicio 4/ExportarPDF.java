public class ExportarPDF extends Decorator{

      // construtor que passa o que deve ser decorado para a classe Decorator
    public ExportarPDF(IRelatorio relatorio) {
        super(relatorio);
    }

      // pega o objeto relatorio e adiciona sua caracteristica especifica, neste caso é uma String 
    @Override
    public String nome() {
        return relatorio.nome() + " e exportar para PDF";
    }
    
}
