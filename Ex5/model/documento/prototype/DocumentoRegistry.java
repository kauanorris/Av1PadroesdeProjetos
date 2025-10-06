package Ex5.model.documento.prototype;

import Ex5.model.documento.Documento;
import Ex5.model.documento.Curriculo;
import Ex5.model.documento.PropostaComercial;
import Ex5.model.documento.Relatorio;

import java.util.HashMap;
import java.util.Map;

public class DocumentoRegistry {
    private Map<String, Documento> modelos;
    
    public DocumentoRegistry() {
        this.modelos = new HashMap<>();
        inicializarModelos();
    }
    
    private void inicializarModelos() {
        modelos.put("CURRICULO", new Curriculo());
        modelos.put("PROPOSTA", new PropostaComercial());
        modelos.put("RELATORIO", new Relatorio());
    }
    
    public Documento obterModelo(String tipo) {
        Documento modelo = modelos.get(tipo.toUpperCase());
        if (modelo != null) {
            return modelo.clone(); 
        }
        throw new IllegalArgumentException("Modelo nao encontrado: " + tipo);
    }
    
    public void registrarModelo(String chave, Documento modelo) {
        modelos.put(chave.toUpperCase(), modelo);
    }
    
    public void listarModelosDisponiveis() {
        System.out.println("MODELOS DE DOCUMENTOS DISPONIVEIS:");
        System.out.println("=====================================");
        modelos.forEach((chave, modelo) -> {
            System.out.println("- " + chave + " - " + modelo.getNome());
        });
        System.out.println();
    }
}