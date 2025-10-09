public class Noticia {
    // atributos privados do tipo texto
    private String titulo;
    private String conteudo;

    // metodo construtor que ao ser instanciado o objeto da classe deve ser passado via parametro o titulo e conteudo da noticia
    public Noticia(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    // retornar o titulo da noticia
    public String getTitulo() {
        return titulo;
    }

    // retornar o conteudo da noticia
    public String getConteudo() {
        return conteudo;
    }
}