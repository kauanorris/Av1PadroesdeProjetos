package Ex4.relatorio.factory;

import Ex4.model.Pedido;
import Ex4.relatorio.Relatorio;
import Ex4.relatorio.RelatorioBasico;
import Ex4.relatorio.decorator.DecoratorEstatisticas;
import Ex4.relatorio.decorator.DecoratorGraficos;
import Ex4.relatorio.decorator.DecoratorPDF;
import java.util.List;

public class FabricaRelatorios {
    
    public enum TipoRelatorio {
        BASICO,
        COM_ESTATISTICAS,
        COM_GRAFICOS,
        COM_PDF,
        ESTATISTICAS_GRAFICOS,
        ESTATISTICAS_PDF,
        GRAFICOS_PDF,
        COMPLETO
    }
    
    public static Relatorio criarRelatorio(List<Pedido> pedidos, TipoRelatorio tipo) {
        Relatorio relatorio = new RelatorioBasico(pedidos);
        
        switch (tipo) {
            case BASICO:
                break;
                
            case COM_ESTATISTICAS:
                relatorio = new DecoratorEstatisticas(relatorio);
                break;
                
            case COM_GRAFICOS:
                relatorio = new DecoratorGraficos(relatorio);
                break;
                
            case COM_PDF:
                relatorio = new DecoratorPDF(relatorio);
                break;
                
            case ESTATISTICAS_GRAFICOS:
                relatorio = new DecoratorGraficos(
                    new DecoratorEstatisticas(relatorio)
                );
                break;
                
            case ESTATISTICAS_PDF:
                relatorio = new DecoratorPDF(
                    new DecoratorEstatisticas(relatorio)
                );
                break;
                
            case GRAFICOS_PDF:
                relatorio = new DecoratorPDF(
                    new DecoratorGraficos(relatorio)
                );
                break;
                
            case COMPLETO:
                relatorio = new DecoratorPDF(
                    new DecoratorGraficos(
                        new DecoratorEstatisticas(relatorio)
                    )
                );
                break;
                
            default:
                break;
        }
        
        return relatorio;
    }
    
    public static Relatorio criarRelatorioPersonalizado(List<Pedido> pedidos, 
                                                      boolean comEstatisticas, 
                                                      boolean comGraficos, 
                                                      boolean comPDF) {
        Relatorio relatorio = new RelatorioBasico(pedidos);
        
        if (comEstatisticas) {
            relatorio = new DecoratorEstatisticas(relatorio);
        }
        
        if (comGraficos) {
            relatorio = new DecoratorGraficos(relatorio);
        }
        
        if (comPDF) {
            relatorio = new DecoratorPDF(relatorio);
        }
        
        return relatorio;
    }
    
    public static Relatorio criarRelatorioPorConfiguracao(List<Pedido> pedidos, String configuracao) {
        Relatorio relatorio = new RelatorioBasico(pedidos);
        
        if (configuracao == null || configuracao.isEmpty()) {
            return relatorio;
        }
        
        String[] partes = configuracao.toLowerCase().split("[+]");
        
        for (String parte : partes) {
            switch (parte.trim()) {
                case "estatisticas":
                    relatorio = new DecoratorEstatisticas(relatorio);
                    break;
                case "graficos":
                    relatorio = new DecoratorGraficos(relatorio);
                    break;
                case "pdf":
                    relatorio = new DecoratorPDF(relatorio);
                    break;
            }
        }
        
        return relatorio;
    }
}