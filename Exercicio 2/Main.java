import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        

        // PlataformaPagamento pagamento1 = new PlataformaPagamento("pix"); 
        // pagamento1.processarPagamento(900.00);

        // PlataformaPagamento pagamento2 = new PlataformaPagamento("boleto"); 
        // pagamento2.processarPagamento(250.00);

        // PlataformaPagamento pagamento3 = new PlataformaPagamento("cartao"); 
        // pagamento3.processarPagamento(1000.70);

        Scanner scanner = new Scanner(System.in);

        String tipo;
        double valor;

        System.out.println("=== Plataforma de Pagamentos ===");

        while (true) {
            System.out.print("Digite o tipo de pagamento [pix, boleto, cartao] ou 0 para sair: ");
            tipo = scanner.nextLine().toLowerCase();

            if (tipo.equals("0")) {
                System.out.println("Programa encerrado.");
                break;
            }

            System.out.print("Digite o valor a ser pago: ");
            valor = scanner.nextDouble();
            scanner.nextLine(); // limpa quebra de linha

            PlataformaPagamento pagamento = new PlataformaPagamento(tipo);
            pagamento.processarPagamento(valor);

            System.out.println(); // separador visual
        }

        scanner.close();
    
    }
}
