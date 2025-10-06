package Ex4.relatorio.decorator;

import Ex4.relatorio.Relatorio;
import Ex4.relatorio.RelatorioBasico;

public class DecoratorGraficos extends RelatorioDecorator {
    
    public DecoratorGraficos(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        adicionarGraficos();
    }

    private void adicionarGraficos() {
        if (relatorioDecorado instanceof RelatorioBasico) {
            RelatorioBasico relatorioBasico = (RelatorioBasico) relatorioDecorado;
            
            StringBuilder graficos = new StringBuilder();
            graficos.append("\nGRÁFICOS E VISUALIZAÇÕES:\n");
            graficos.append("-------------------------\n");
            graficos.append("[Gráfico de Barras - Vendas por Mês]\n");
            graficos.append("Jan: ██████████ (R$ 5.200,00)\n");
            graficos.append("Fev: ████████████ (R$ 6.800,00)\n");
            graficos.append("Mar: █████████ (R$ 4.500,00)\n");
            graficos.append("\n[Gráfico de Pizza - Categorias]\n");
            graficos.append("Eletrônicos: ████████████ 45%\n");
            graficos.append("Roupas: ████████ 30%\n");
            graficos.append("Livros: ██████ 25%\n");
            graficos.append("\n[Gráfico de Linhas - Tendência]\n");
            graficos.append("▶ Crescimento: ↗ 15% este mês\n");
            graficos.append("▶ Previsão: → 12% próximo mês\n");
            
            relatorioBasico.adicionarConteudo(graficos.toString());
        }
    }
}