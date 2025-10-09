public interface IObservador {
    // o observador notifica o Leitor sobre a noticia adicionada caso ela seja de um tópico no qual o Leitor está inscrito
    void notificar(String nomeTopico, Noticia noticia);
}