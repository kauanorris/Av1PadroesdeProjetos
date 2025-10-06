package Ex5.model.documento;

public class Curriculo extends DocumentoBasico {
    
    public Curriculo() {
        super("Curriculo Profissional", "Modelo para curriculos profissionais");
        adicionarSecoesPadrao();
    }
    
    public Curriculo(Curriculo modelo) {
        super(modelo);
    }
    
    private void adicionarSecoesPadrao() {
        adicionarSecao("Dados Pessoais");
        adicionarSecao("Formacao Academica");
        adicionarSecao("Experiencia Profissional");
        adicionarSecao("Habilidades Tecnicas");
        adicionarSecao("Idiomas");
    }
    
    @Override
    public Documento clone() {
        return new Curriculo(this);
    }
}