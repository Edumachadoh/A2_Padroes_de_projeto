import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        

        // Deixei comentado, mas é o jeito "simples", de chamar um pagamento de cada tipo
        // PlataformaPagamento pagamento1 = new PlataformaPagamento("pix"); 
        // pagamento1.processarPagamento(900.00);

        // PlataformaPagamento pagamento2 = new PlataformaPagamento("boleto"); 
        // pagamento2.processarPagamento(250.00);

        // PlataformaPagamento pagamento3 = new PlataformaPagamento("cartao"); 
        // pagamento3.processarPagamento(1000.70);

        // inicialização do Scanner que vai ler a variável digitada depois
        Scanner scanner = new Scanner(System.in);

        // inicialização de uma variavel para armazenar o tipo do pagamento e outra para o valor do pagamento
        String tipo;
        double valor;

        System.out.println("=== Plataforma de Pagamentos ===");

        // loop while para o usuario realizar varios pagamentos ou um, depende do que ele quiser
        while (true) {
            // escrever no terminal as instruções de escolha de pagamento
            System.out.print("Digite o tipo de pagamento [pix, boleto, cartao] ou 0 para sair: ");
            // armazenar o tipo que o usuário escrever e trasnforma-lo em minúsculo
            tipo = scanner.nextLine().toLowerCase();

            // se o tipo for igual a 0, o programa se encerra
            if (tipo.equals("0")) {
                System.out.println("Programa encerrado.");
                break;
            }

            // instrucao para o usuario digitar o valor a ser pago
            System.out.print("Digite o valor a ser pago: ");
            // armazenar o valor a ser pago digitado pelo usuário
            valor = scanner.nextDouble();
            // limpa quebra de linha
            scanner.nextLine(); 

            // criar uma plataforma de pagamento que recebe o parâmetro do tipo 'tipo', que é uma string, para que no futuro essa string seja usada para dinamicamente selecionar um tipo de pagamento
            PlataformaPagamento pagamento = new PlataformaPagamento(tipo);
            // o pagamento realiza o método de processar pagamento, que envolve criar o pagamento e processa-lo, recebendo como parâmetro o valor, pois o tipo já está definido
            pagamento.processarPagamento(valor);

            // separador visual
            System.out.println(); 
        }

        scanner.close();
    
    }
}
