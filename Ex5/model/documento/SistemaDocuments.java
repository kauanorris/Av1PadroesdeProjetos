package Ex5.model.documento;

import Ex5.model.documento.prototype.DocumentoRegistry;
import Ex5.model.documento.factory.FabricaDocumentos;

public class SistemaDocuments {
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE MODELOS DE DOCUMENTOS - EXERCICIO 5");
        System.out.println("=================================================\n");
        DocumentoRegistry registry = new DocumentoRegistry();
        registry.listarModelosDisponiveis();
        System.out.println("1. CRIANDO CURRICULO PERSONALIZADO:");
        Documento curriculo1 = registry.obterModelo("CURRICULO");
        curriculo1.personalizar("Azul Profissional", "Calibri", "Logo Tech Solutions");
        curriculo1.exibir();
        System.out.println("2. CRIANDO SEGUNDO CURRICULO:");
        Documento curriculo2 = registry.obterModelo("CURRICULO");
        curriculo2.personalizar("Verde e Cinza", "Georgia", "Logo Pessoal");
        curriculo2.exibir();
        System.out.println("3. CRIANDO PROPOSTA COMERCIAL:");
        Documento proposta1 = registry.obterModelo("PROPOSTA");
        proposta1.personalizar("Vermelho Corporativo", "Helvetica", "Logo Empresa XYZ");
        proposta1.exibir();
        System.out.println("4. CRIANDO RELATORIO TECNICO:");
        Documento relatorio1 = registry.obterModelo("RELATORIO");
        relatorio1.personalizar("Preto e Branco", "Courier New", "Logo Tecnico");
        relatorio1.exibir();
        System.out.println("5. VERIFICACAO DE INSTANCIAS:");
        System.out.println("   Curriculo 1 e 2 sao a mesma instancia? " + (curriculo1 == curriculo2));
        System.out.println("   Curriculo 1 e 2 tem mesmo nome? " + 
                          curriculo1.getNome().equals(curriculo2.getNome()));
        System.out.println("\n6. USANDO FABRICA DE DOCUMENTOS:");
        System.out.println("====================================");
        FabricaDocumentos fabrica = new FabricaDocumentos();
        Documento propostaFabrica = fabrica.criarDocumentoPersonalizado(
            "PROPOSTA", "Dourado Premium", "Garamond", "Logo Luxury Brand");
        if (propostaFabrica != null) {
            propostaFabrica.exibir();
        }
    }
}