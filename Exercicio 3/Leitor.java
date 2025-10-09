public class Leitor implements IObservador {
    // atributo privado, ou seja, somente é acessado via metodo da classe (como getNome), do tipo texto
    private String nome;

    // construtor da classe TopicoNoticia, que ao ser sintanciado ja passa por parâmetro o nome do topico de noticia, e o armazena no atribudo nome da classe
     public Leitor(String nome) {
        this.nome = nome;
    }

    // cumpre o contrado de IObservador
    // logo o leitor recebe uma notificação do observador quando surge uma noticia de seu interesse
    @Override
    public void notificar(String nomeTopico, Noticia noticia) {
         System.out.println("Notificação para " + this.nome + ": Nova matéria no tópico '" + nomeTopico + "' -> '" + noticia.getTitulo() + "'");
    }

    // metodo set para retornar o nome do Leitor
    public String getNome() {
        return this.nome;
    }
    
}
