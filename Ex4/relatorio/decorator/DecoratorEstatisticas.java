package Ex4.relatorio.decorator;

import Ex4.relatorio.Relatorio;
import Ex4.relatorio.RelatorioBasico;
import Ex4.model.Pedido;
import java.util.List;

public class DecoratorEstatisticas extends RelatorioDecorator {
    
    public DecoratorEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        adicionarEstatisticas();
    }

    private void adicionarEstatisticas() {
        List<Pedido> pedidos = obterPedidos();
        
        if (pedidos != null && !pedidos.isEmpty()) {
            double faturamentoTotal = calcularFaturamentoTotal(pedidos);
            double ticketMedio = faturamentoTotal / pedidos.size();
            double maiorPedido = encontrarMaiorPedido(pedidos);
            
            StringBuilder estatisticas = new StringBuilder();
            estatisticas.append("\nESTATÍSTICAS DE FATURAMENTO:\n");
            estatisticas.append("---------------------------\n");
            estatisticas.append(String.format("Faturamento Total: R$ %.2f\n", faturamentoTotal));
            estatisticas.append(String.format("Ticket Médio: R$ %.2f\n", ticketMedio));
            estatisticas.append(String.format("Maior Pedido: R$ %.2f\n", maiorPedido));
            estatisticas.append(String.format("Quantidade de Pedidos: %d\n", pedidos.size()));
            
            adicionarAoRelatorio(estatisticas.toString());
        }
    }

    private List<Pedido> obterPedidos() {
        if (relatorioDecorado instanceof RelatorioBasico) {
            return ((RelatorioBasico) relatorioDecorado).getPedidos();
        }
        return null;
    }

    private void adicionarAoRelatorio(String conteudo) {
        if (relatorioDecorado instanceof RelatorioBasico) {
            ((RelatorioBasico) relatorioDecorado).adicionarConteudo(conteudo);
        }
    }

    private double calcularFaturamentoTotal(List<Pedido> pedidos) {
        double total = 0;
        for (Pedido pedido : pedidos) {
            total += pedido.getValor();
        }
        return total;
    }

    private double encontrarMaiorPedido(List<Pedido> pedidos) {
        double maior = 0;
        for (Pedido pedido : pedidos) {
            if (pedido.getValor() > maior) {
                maior = pedido.getValor();
            }
        }
        return maior;
    }
}