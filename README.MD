# Padrões de Projeto - Exercícios

Este README.md contém o motivo da escolha dos padrões de projeto e ao final a modelagem das classes padrão UML contida em um arquivo draw.io.

## Exercício 1: Tipos de transporte

### Padrão utilizado: 
Factory Method

### Explicação
O problema consiste em um sistema de logística que precisa criar diferentes tipos of transporte (Navio, Trem) sem que o código principal necessite conhecer os detalhes da criação de cada um, tratando todos os tipos de forma genérica. O padrão que mais se adequa a essa questão é o Factory Method. Essa escolha foi feita pois o padrão faz com que o cliente acesse a fábrica de um meio de transporte, e não a classe concreta diretamente, delegando as responsabilidades de criação para a fábrica. Nessa solução, mantém-se a atribuição das regras de negócio para a classe concreta, respeitando o que foi solicitado no exercício. Um bônus que o padrão traz é a facilidade para criar novos meios de transporte, o que melhora a manutenibilidade e a escalabilidade do sistema.

## Exercício 2: Meios de pagamento

### Padrão utilizado: 
Factory Method

### Explicação
O problema consiste em instanciar dinamicamente meios de pagamento (Pix, boleto e cartão). Nesse exercício, foi utilizada uma versão mais simplificada do Factory Method, na qual foi criada uma fábrica que instancia os meios de pagamento por meio de uma estrutura condicional. Ou seja, a responsabilidade de instanciar o objeto correto é da classe de fábrica. Essa abordagem facilita a manutenção e a criação de novos meios de pagamento por sua simplicidade, exigindo que o cliente saiba apenas o tipo de pagamento que a fábrica deve criar.

## Exercício 3: Notificação automática aos leitores 

### Padrão utilizado: 
Observer

### Explicação
O problema do exercício 3 trata de um sistema de notificação automática no qual os leitores podem se inscrever em determinados tópicos para serem avisados quando uma notícia de seu interesse for publicada. Como se trata de notificações, esse é o cenário ideal para utilizar o padrão Observer. Ele foi escolhido pois é possível identificar, pelo enunciado, que os leitores são os "observadores" (quem será notificado), e os "observados" são os tópicos de notícia nos quais eles se inscreveram. Outro ponto positivo dessa solução é que os tópicos não precisam conhecer detalhes dos leitores, mantendo apenas uma lista de objetos que implementam a interface IObservador e os notificando quando seu estado muda. Essa abordagem permite adicionar novos tipos de leitores sem precisar alterar a classe do tópico de notícia.

## Exercício 4: Relatórios 

### Padrão utilizado: 
Decorator

### Explicação
O problema diz respeito à geração de um relatório de vendas em vários formatos, permitindo que o gestor (cliente) adicione funcionalidades como estatísticas de faturamento, gráficos ou exportação em PDF. O padrão Decorator é ideal para este cenário, pois permite que o gestor gere um relatório simples ou combinações, como um relatório com gráficos, com gráficos e estatísticas, ou todas as funcionalidades juntas. Em resumo, ele pode adicionar ou não as funcionalidades que deseja. Isso é possível graças ao uso da interface IRelatorio, que é implementada tanto pela classe base (Vendas) quanto pela classe abstrata Decorator, que, por sua vez, é estendida pelas classes concretas que representam cada funcionalidade adicional.



## Modelagem das classes
A modelagem de classes foi feita no draw.io, no qual cada exercício está cercado por um retângulo. Segue o link do arquivo draw.io https://drive.google.com/file/d/11gfz5KnnAsZaGadP8bdv41i18J809zHh/view?usp=sharing