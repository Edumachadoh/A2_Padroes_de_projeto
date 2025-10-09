public interface IAssunto {
    // assunto é o que será observado 
    void inscrever(IObservador observador);

    // notifica os observadores com informações da noticia criada
    void notificarObservadores();
}