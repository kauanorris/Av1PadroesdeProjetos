package Ex3.leitores;

import Ex3.interfac.ILeitor;
import java.util.ArrayList;
import java.util.List;

public abstract class Leitor implements ILeitor {
    protected String nome;
    protected String email;
    protected List<String[]> notificacoesRecebidas;
    protected boolean ativo;

    public Leitor(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.notificacoesRecebidas = new ArrayList<>();
        this.ativo = true;
    }

    @Override
    public void receberNoticia(String titulo, String topico) {
        notificacoesRecebidas.add(new String[]{titulo, topico});
        processarNotificacao(titulo, topico);
    }

    @Override
    public boolean validarInscricao() {
        return ativo && nome != null && !nome.isEmpty() && email != null && email.contains("@");
    }

    protected abstract void processarNotificacao(String titulo, String topico);

    public void mostrarHistorico() {
        System.out.println("\n--- Histórico de " + nome + " (" + obterTipo() + ") ---");
        for (String[] notificacao : notificacoesRecebidas) {
            System.out.println(" 📨 " + notificacao[1] + ": " + notificacao[0]);
        }
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}