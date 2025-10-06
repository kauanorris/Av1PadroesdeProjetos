package Ex5.model.documento;

import java.util.ArrayList;
import java.util.List;

public abstract class DocumentoBasico implements Documento {
    protected String nome;
    protected String conteudoBase;
    protected String cores;
    protected String fontes;
    protected String logotipo;
    protected List<String> secoes;
    
    public DocumentoBasico(String nome, String conteudoBase) {
        this.nome = nome;
        this.conteudoBase = conteudoBase;
        this.secoes = new ArrayList<>();
        this.cores = "Padrão";
        this.fontes = "Arial";
        this.logotipo = "Logo Padrão";
    }
    
    // Construtor de cópia para clonagem
    public DocumentoBasico(DocumentoBasico modelo) {
        this.nome = modelo.nome;
        this.conteudoBase = modelo.conteudoBase;
        this.cores = modelo.cores;
        this.fontes = modelo.fontes;
        this.logotipo = modelo.logotipo;
        this.secoes = new ArrayList<>(modelo.secoes);
    }
    
    @Override
    public String getNome() {
        return nome;
    }
    
    @Override
    public void personalizar(String cores, String fontes, String logotipo) {
        this.cores = cores;
        this.fontes = fontes;
        this.logotipo = logotipo;
        System.out.println("✅ Documento personalizado: " + nome);
        System.out.println("   🎨 Cores: " + cores);
        System.out.println("   🔤 Fontes: " + fontes);
        System.out.println("   📷 Logo: " + logotipo);
    }
    
    public void adicionarSecao(String secao) {
        this.secoes.add(secao);
    }
    
    @Override
    public String gerarConteudo() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(nome).append(" ===\n");
        sb.append("Conteúdo Base: ").append(conteudoBase).append("\n");
        sb.append("🎨 Cores: ").append(cores).append("\n");
        sb.append("🔤 Fontes: ").append(fontes).append("\n");
        sb.append("📷 Logotipo: ").append(logotipo).append("\n");
        sb.append("📑 Seções: ").append(String.join(", ", secoes)).append("\n");
        return sb.toString();
    }
    
    @Override
    public void exibir() {
        System.out.println(gerarConteudo());
        System.out.println("─────────────────────────────────────");
    }
    
    // Método clone abstrato - deve ser implementado pelas subclasses
    @Override
    public abstract Documento clone();
}