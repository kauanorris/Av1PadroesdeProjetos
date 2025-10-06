package Ex3;

import Ex3.Singleton.SistemaNoticias;
import Ex3.leitores.LeitorEmail;
import Ex3.leitores.LeitorPush;
import Ex3.leitores.LeitorSMS;
import Ex3.interfac.ILeitor;

public class Main {
    public static void main(String[] args) {
        System.out.println(" INICIANDO SISTEMA DE NOTÍCIAS");
        System.out.println("=============================================================================");
        
        // Obtém a instância única do sistema (Singleton)
        SistemaNoticias sistema = SistemaNoticias.getInstance();
        
        // Criando leitores de diferentes tipos
        System.out.println("\n=== CRIANDO LEITORES ===");
        ILeitor[] leitores = {
            new LeitorEmail("João Silva", "joao.silva@email.com"),
            new LeitorPush("Maria Santos", "maria.santos@email.com"),
            new LeitorSMS("Pedro Costa", "(11) 99999-9999"),
            new LeitorEmail("Ana Oliveira", "ana.oliveira@email.com"),
            new LeitorPush("Carlos Souza", "carlos.souza@email.com")
        };
        
        // Mostrando tipos de leitores - CORREÇÃO: usar getNome() correto para cada tipo
        System.out.println("\n=== TIPOS DE LEITORES ===");
        for (ILeitor leitor : leitores) {
            if (leitor instanceof LeitorEmail) {
                System.out.println("• " + ((LeitorEmail) leitor).getNome() + " - " + leitor.obterTipo());
            } else if (leitor instanceof LeitorPush) {
                System.out.println("• " + ((LeitorPush) leitor).getNome() + " - " + leitor.obterTipo());
            } else if (leitor instanceof LeitorSMS) {
                System.out.println("• " + ((LeitorSMS) leitor).getNome() + " - " + leitor.obterTipo());
            }
        }
        
        // Realizando inscrições nos tópicos
        System.out.println("\n=== REALIZANDO INSCRIÇÕES ===");
        sistema.inscrever(leitores[0], "política");
        sistema.inscrever(leitores[0], "tecnologia");
        sistema.inscrever(leitores[1], "esportes");
        sistema.inscrever(leitores[1], "política");
        sistema.inscrever(leitores[2], "tecnologia");
        sistema.inscrever(leitores[2], "esportes");
        sistema.inscrever(leitores[3], "política");
        sistema.inscrever(leitores[3], "tecnologia");
        sistema.inscrever(leitores[4], "esportes");
        
        // Mostrando estatísticas após inscrições
        sistema.mostrarEstatisticas();
        
        // Publicando notícias
        System.out.println("\n=== PUBLICANDO NOTÍCIAS ===");
        
        // Notícias de Política
        sistema.publicarNoticia("Novo presidente é eleito com maioria dos votos", "política");
        sistema.publicarNoticia("Congresso aprova nova reforma tributária", "política");
        
        // Notícias de Esportes
        sistema.publicarNoticia("Time local vence o campeonato estadual", "esportes");
        sistema.publicarNoticia("Seleção brasileira se classifica para a copa", "esportes");
        
        // Notícias de Tecnologia
        sistema.publicarNoticia("Nova versão do Java é lançada com melhorias de performance", "tecnologia");
        sistema.publicarNoticia("Startup brasileira é premiada em competição internacional", "tecnologia"); 
        
        // Testando publicação em tópico inválido
        System.out.println("\n=== TESTANDO TÓPICO INVÁLIDO ===");
        sistema.publicarNoticia("Notícia sobre cultura", "cultura");
        
        // Mostrando estatísticas finais
        System.out.println("\n=== ESTATÍSTICAS FINAIS ===");
        sistema.mostrarEstatisticas();
        
        // Mostrando histórico de alguns leitores - CORREÇÃO: cast correto
        System.out.println("\n=== HISTÓRICOS DOS LEITORES ===");
        ((LeitorEmail) leitores[0]).mostrarHistorico();
        ((LeitorPush) leitores[1]).mostrarHistorico();
        ((LeitorSMS) leitores[2]).mostrarHistorico();
        
        
    }
}