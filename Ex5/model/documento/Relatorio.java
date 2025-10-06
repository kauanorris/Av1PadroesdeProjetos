package Ex5.model.documento;

public class Relatorio extends DocumentoBasico {
    
    public Relatorio() {
        super("Relatorio Tecnico", "Modelo para relatorios tecnicos");
        adicionarSecoesPadrao();
    }
    
    // Construtor de cópia
    public Relatorio(Relatorio modelo) {
        super(modelo);
    }
    
    private void adicionarSecoesPadrao() {
        adicionarSecao("Resumo Executivo");
        adicionarSecao("Metodologia");
        adicionarSecao("Resultados");
        adicionarSecao("Conclusoes");
        adicionarSecao("Recomendacoes");
    }
    
    @Override
    public Documento clone() {
        return new Relatorio(this);
    }
}