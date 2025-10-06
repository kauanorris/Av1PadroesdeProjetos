package Ex4.relatorio.decorator;

import Ex4.relatorio.Relatorio;

public class DecoratorPDF extends RelatorioDecorator {
    
    public DecoratorPDF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        exportarParaPDF();
    }

    private void exportarParaPDF() {
        System.out.println("=== EXPORTANDO PARA PDF ===");
        System.out.println("📄 Gerando arquivo PDF com o conteúdo...");
        System.out.println("🖨️  Layout otimizado para impressão");
        System.out.println("📊 Cabeçalho e rodapé adicionados");
        System.out.println("💾 Arquivo: relatorio_vendas_" + System.currentTimeMillis() + ".pdf");
        System.out.println("✅ Exportação concluída com sucesso!\n");
    }

    @Override
    public String getConteudo() {
        return super.getConteudo() + "\n[📄 Relatório exportado para PDF]";
    }
}