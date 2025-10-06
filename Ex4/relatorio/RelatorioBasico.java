package Ex4.relatorio;

import Ex4.model.Pedido;
import java.util.List;

public class RelatorioBasico implements Relatorio {
    private List<Pedido> pedidos;
    private StringBuilder conteudo;

    public RelatorioBasico(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        this.conteudo = new StringBuilder();
    }

    @Override
    public void gerar() {
        conteudo.setLength(0); 
        conteudo.append("=== RELATÓRIO DE VENDAS ===\n\n");
        conteudo.append("LISTA DE PEDIDOS:\n");
        conteudo.append("-----------------\n");
        
        for (Pedido pedido : pedidos) {
            conteudo.append(String.format("Pedido #%d: %s - R$ %.2f\n", 
                pedido.getId(), pedido.getCliente(), pedido.getValor()));
        }
        conteudo.append("\nTotal de pedidos: ").append(pedidos.size()).append("\n");
    }

    @Override
    public String getConteudo() {
        return conteudo.toString();
    }

    public void adicionarConteudo(String novoConteudo) {
        this.conteudo.append(novoConteudo);
    }

    public List<Pedido> getPedidos() {
        return this.pedidos;
    }
}