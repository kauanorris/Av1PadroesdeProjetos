package Ex3.leitores;

public class LeitorPush extends Leitor {
    
    public LeitorPush(String nome, String email) {
        super(nome, email);
    }

    @Override
    protected void processarNotificacao(String titulo, String topico) {
        System.out.println(" PUSH para " + nome + ": '" + titulo + "'");
    }

    @Override
    public String obterTipo() {
        return "Leitor por Notificação Push";
    }
}