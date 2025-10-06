package Ex5.model.documento.factory;

import Ex5.model.documento.Documento;
import Ex5.model.documento.prototype.DocumentoRegistry;

public class FabricaDocumentos {
    private DocumentoRegistry registry;
    
    public FabricaDocumentos() {
        this.registry = new DocumentoRegistry();
    }
    
    public Documento criarDocumentoPersonalizado(String tipo, String cores, String fontes, String logotipo) {
        try {
            Documento documento = registry.obterModelo(tipo);
            documento.personalizar(cores, fontes, logotipo);
            return documento;
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
            return null;
        }
    }
    
    public void mostrarCatalogo() {
        registry.listarModelosDisponiveis();
    }
}