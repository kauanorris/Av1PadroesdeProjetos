package Ex5.model.documento;

public class PropostaComercial extends DocumentoBasico {
    
    public PropostaComercial() {
        super("Proposta Comercial", "Modelo para propostas comerciais");
        adicionarSecoesPadrao();
    }
    
    // Construtor de cópia
    public PropostaComercial(PropostaComercial modelo) {
        super(modelo);
    }
    
    private void adicionarSecoesPadrao() {
        adicionarSecao("Introducao");
        adicionarSecao("Escopo do Projeto");
        adicionarSecao("Cronograma");
        adicionarSecao("Orcamento");
        adicionarSecao("Termos e Condicoes");
    }
    
    @Override
    public Documento clone() {
        return new PropostaComercial(this);
    }
}