public class PortalNoticias {
    public static void main(String[] args) {
       // criação dos assuntos Esportes, Tecnologia e Politica
       // o nome do topico é passado via parametro no método construtor da propria classe 'TopicoNoticia'   
        TopicoNoticia esportes = new TopicoNoticia("Esportes");
        TopicoNoticia tecnologia = new TopicoNoticia("Tecnologia");
        TopicoNoticia politica = new TopicoNoticia("Politica");
        
        // criacao dos leitores Joao, Marie, Eduardo e Escobar
        // o nome do leitor é passado via parametro no método construtor da propria classe 'Leitor'   
        Leitor Joao = new Leitor("João");
        Leitor Maria = new Leitor("Maria");
        Leitor Eduardo = new Leitor("Eduardo");
        Leitor Escobar = new Leitor("Escobar");

        System.out.println("--- Inscrições ---");
        
        // os leitores se inscrevem nos topicos de noticias
        // para fazer isso é necessário passar o nome do objeto leitor, que é a pessoa que quer se inscrever no topico, e passa-lo no parametro do metodo inscrever
        esportes.inscrever(Joao);
        tecnologia.inscrever(Joao);

        esportes.inscrever(Eduardo);
        tecnologia.inscrever(Eduardo);

        tecnologia.inscrever(Escobar);
        politica.inscrever(Escobar);
        
        politica.inscrever(Maria);

        System.out.println("\n--- Publicações ---");

        // publicação das notícias
        // o topico de noticia executa o metodo publicarNovaNoticia, que recebe por parametro uma noticia que pode ser manipulada dentro da sua classe porque TopicoNoticia tem um atributo noticia do tipo Noticia, e como o metodo construtor de noticia exige passar via parametro o conteudo e o titulo da notica, eles são inseridos.

        esportes.publicarNovaNoticia(new Noticia("Jogaço hoje em Porto Alegre", "6x0 do Internacional para cima do Corinthians, um baile do time gaúcho"));

        tecnologia.publicarNovaNoticia(new Noticia("Python em decadência...", "CEO da OPEN.IA diz que adotou a linguagem mais famosa do mercado em seu modelo de IA e se arrependeu"));
        
        
        esportes.publicarNovaNoticia(new Noticia("O maior peixe do mundo já pescado", "Roberto Welinton pescou nesse final de semana o maior peixe do mundo, no campeonato mundial de pesca em Curitiba")); 

        politica.publicarNovaNoticia(new Noticia("Governadores tiram ferias de 120 dias", "Parece brincadeira, mas governadores do brasil tiram 120 de férias na Ilha do Mel a partir de Agosto")); 
    }
     
}
