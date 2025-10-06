package Ex4;

import Ex4.model.Pedido;
import Ex4.relatorio.Relatorio;
import Ex4.relatorio.factory.FabricaRelatorios;
import java.util.Arrays;
import java.util.List;

public class SistemaRelatorios {
    public static void main(String[] args) {
        List<Pedido> pedidos = Arrays.asList(
            new Pedido(1, "João Silva", 1500.00),
            new Pedido(2, "Maria Santos", 2800.50),
            new Pedido(3, "Pedro Oliveira", 3200.75),
            new Pedido(4, "Ana Costa", 5000.00),
            new Pedido(5, "Carlos Lima", 1800.25)
        );

        System.out.println("=== SISTEMA DE RELATÓRIOS COM FACTORY ===\n");

        demonstrarUsoFactory(pedidos);
            
        demonstrarConfiguracoesPersonalizadas(pedidos);
    }

    private static void demonstrarUsoFactory(List<Pedido> pedidos) {
        System.out.println("=== DEMONSTRAÇÃO DA FÁBRICA ===");
        
        System.out.println("\n1.  RELATÓRIO BÁSICO:");
        Relatorio basico = FabricaRelatorios.criarRelatorio(
            pedidos, FabricaRelatorios.TipoRelatorio.BASICO);
        basico.gerar();
        System.out.println(basico.getConteudo());

        System.out.println("\n2.  RELATÓRIO COM ESTATÍSTICAS:");
        Relatorio comEstatisticas = FabricaRelatorios.criarRelatorio(
            pedidos, FabricaRelatorios.TipoRelatorio.COM_ESTATISTICAS);
        comEstatisticas.gerar();
        System.out.println(comEstatisticas.getConteudo());

        System.out.println("\n3.  RELATÓRIO COM GRÁFICOS:");
        Relatorio comGraficos = FabricaRelatorios.criarRelatorio(
            pedidos, FabricaRelatorios.TipoRelatorio.COM_GRAFICOS);
        comGraficos.gerar();
        System.out.println(comGraficos.getConteudo());
        
        System.out.println("\n4.  RELATÓRIO COMPLETO:");
        Relatorio completo = FabricaRelatorios.criarRelatorio(
            pedidos, FabricaRelatorios.TipoRelatorio.COMPLETO);
        completo.gerar();
        System.out.println(completo.getConteudo());

        System.out.println("\n5.  RELATÓRIO ESTATÍSTICAS + PDF:");
        Relatorio estatisticasPDF = FabricaRelatorios.criarRelatorio(
            pedidos, FabricaRelatorios.TipoRelatorio.ESTATISTICAS_PDF);
        estatisticasPDF.gerar();
        System.out.println(estatisticasPDF.getConteudo());
    }

    private static void demonstrarConfiguracoesPersonalizadas(List<Pedido> pedidos) {
        System.out.println("\n=== CONFIGURAÇÕES PERSONALIZADAS ===");
        
        System.out.println("\n1.  RELATÓRIO PERSONALIZADO (Estatísticas + Gráficos):");
        Relatorio personalizado1 = FabricaRelatorios.criarRelatorioPersonalizado(
            pedidos, true, true, false);
        personalizado1.gerar();
        System.out.println(personalizado1.getConteudo());

        System.out.println("\n2.  RELATÓRIO POR CONFIGURAÇÃO (graficos+pdf):");
        Relatorio personalizado2 = FabricaRelatorios.criarRelatorioPorConfiguracao(
            pedidos, "graficos+pdf");
        personalizado2.gerar();
        System.out.println(personalizado2.getConteudo());

        System.out.println("\n3. RELATÓRIO TODAS FUNCIONALIDADES:");
        Relatorio personalizado3 = FabricaRelatorios.criarRelatorioPorConfiguracao(
            pedidos, "estatisticas+graficos+pdf");
        personalizado3.gerar();
        System.out.println(personalizado3.getConteudo());
    }
}