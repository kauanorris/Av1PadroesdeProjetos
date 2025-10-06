package Ex3.leitores;

public class LeitorEmail extends Leitor{
    
    public LeitorEmail(String nome, String email) {
        super(nome, email);
    }

    @Override
    protected void processarNotificacao(String titulo, String topico) {
        System.out.println(" EMAIL para " + nome + ": '" + titulo + "' - Enviado para " + email);
    }

    @Override
    public String obterTipo() {
        return "Leitor por Email";
    }
}