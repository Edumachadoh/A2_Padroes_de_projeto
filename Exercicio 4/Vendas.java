import java.util.ArrayList;
import java.util.List;

public class Vendas implements IRelatorio{
    // lista de Strings para armazenar as vendas
    public List <String> listaVendas = new ArrayList<>();

    // metodo da interface, retorna uma String base do relatório
    @Override
    public String nome() {
        return "Embalagens para a Sadia";
    }

    // metodo específico para adicionar vendas a lista de vendas
    public void adicionarVenda(String venda) {
        this.listaVendas.add(venda);
    }
    
}
