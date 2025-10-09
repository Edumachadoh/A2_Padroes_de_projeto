import java.util.ArrayList;
import java.util.List;

// TopicoNoticia implementa todos os metodos de IAssunto
public class TopicoNoticia implements IAssunto{
    // atributo privado para guardar o nome do topico de noticia
    private String nome;
    // atributo privado que guarda a lista de observadores (inscritos) deste topico
    private List<IObservador> leitoresInscritos = new ArrayList<>();
    // atributo privado que guarda a noticia criada, que será enviada posteriormente aos inscritos
    private Noticia noticia;

    // construtor da classe TopicoNoticia, que ao ser sintanciado ja passa por parâmetro o nome do topico de noticia, e o armazena no atribudo nome da classe
    public TopicoNoticia(String nome) {
        this.nome = nome; 
    }

    // publica uma nova noticia do tipo noticia e notifica os observadores desse topico de noticia que ela foi publicada
    public void publicarNovaNoticia(Noticia noticia) {
        System.out.println("\nNova noticia publicada de '" + this.nome + "': " + noticia.getTitulo());
        this.noticia = noticia;
        notificarObservadores();
    }

    // adiciona observadores (leitores) ao topico de noticia
    @Override
    public void inscrever(IObservador observador) {
         leitoresInscritos.add(observador);
        System.out.println(((Leitor) observador).getNome() + " se inscreveu em "+ this.nome);
    }

    // notifica os observadores que estão inscritos nesse topico de noticia, com o conteudo e titulo da propria noticia
    @Override
    public void notificarObservadores() {
        for (IObservador leitor : this.leitoresInscritos) {
        leitor.notificar(this.nome, this.noticia);
    }
    }
}
