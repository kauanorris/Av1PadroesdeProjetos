package Ex3.Singleton;

import Ex3.interfac.ISistemaNoticias;
import Ex3.interfac.ILeitor;
import Ex3.leitores.Leitor; // ✅ Import adicionado
import java.util.*;

public class SistemaNoticias implements ISistemaNoticias {
    private static SistemaNoticias instance;
    private Map<String, List<ILeitor>> inscricoes;
    private int totalNoticias;

    private SistemaNoticias() {
        this.inscricoes = new HashMap<>();
        this.totalNoticias = 0;
        System.out.println("Sistema de notícias inicializado!");
    }

    public static synchronized SistemaNoticias getInstance() {
        if (instance == null) {
            instance = new SistemaNoticias();
        }
        return instance;
    }

    @Override
    public void inscrever(ILeitor leitor, String topico) {
        if (!leitor.validarInscricao()) {
            
            System.out.println(" Inscrição inválida para " + ((Leitor) leitor).getNome());
            return;
        }

        if (!inscricoes.containsKey(topico)) {
            inscricoes.put(topico, new ArrayList<>());
        }

        if (!inscricoes.get(topico).contains(leitor)) {
            inscricoes.get(topico).add(leitor);
            
            System.out.println("✓ " + ((Leitor) leitor).getNome() + " inscrito em " + topico + " (" + leitor.obterTipo() + ")");
        }
    }

    @Override
    public void publicarNoticia(String titulo, String topico) {
        if (!validarPublicacao(topico)) {
            System.out.println(" Não é possível publicar notícia em " + topico);
            return;
        }

        System.out.println("\n📰 PUBLICANDO: " + titulo + " (" + topico + ")");
        totalNoticias++;

        if (inscricoes.containsKey(topico)) {
            for (ILeitor leitor : inscricoes.get(topico)) {
                leitor.receberNoticia(titulo, topico);
            }
        } else {
            System.out.println("  Nenhum leitor inscrito em " + topico);
        }
    }

    @Override
    public boolean validarPublicacao(String topico) {
        return topico != null && !topico.isEmpty() && 
               Arrays.asList("política", "esportes", "tecnologia").contains(topico);
    }

    @Override
    public Map<String, Integer> obterEstatisticas() {
        Map<String, Integer> estatisticas = new HashMap<>();
        estatisticas.put("totalTopicos", inscricoes.size());
        estatisticas.put("totalNoticias", totalNoticias);
        
        int totalLeitores = 0;
        for (List<ILeitor> leitores : inscricoes.values()) {
            totalLeitores += leitores.size();
        }
        estatisticas.put("totalLeitores", totalLeitores);
        
        return estatisticas;
    }

    public void mostrarEstatisticas() {
        Map<String, Integer> stats = obterEstatisticas();
        System.out.println("\n--- ESTATÍSTICAS DO SISTEMA ---");
        System.out.println(" Total de tópicos: " + stats.get("totalTopicos"));
        System.out.println(" Total de notícias: " + stats.get("totalNoticias"));
        System.out.println(" Total de leitores: " + stats.get("totalLeitores"));
        
        for (String topico : inscricoes.keySet()) {
            System.out.println("  📋 " + topico + ": " + inscricoes.get(topico).size() + " leitores");
        }
    }

    public Set<String> getTopicosAtivos() {
        return inscricoes.keySet();
    }
}