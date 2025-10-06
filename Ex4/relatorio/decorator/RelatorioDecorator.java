package Ex4.relatorio.decorator;

import Ex4.relatorio.Relatorio;

public abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorioDecorado;

    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorioDecorado = relatorio;
    }

    @Override
    public void gerar() {
        relatorioDecorado.gerar();
    }

    @Override
    public String getConteudo() {
        return relatorioDecorado.getConteudo();
    }
}