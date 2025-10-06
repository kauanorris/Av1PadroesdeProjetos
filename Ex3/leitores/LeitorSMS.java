package Ex3.leitores;

public class LeitorSMS extends Leitor {
    private String telefone;

    public LeitorSMS(String nome, String telefone) {
        super(nome, "");
        this.telefone = telefone;
    }

    @Override
    protected void processarNotificacao(String titulo, String topico) {
        String mensagem = titulo.length() > 30 ? titulo.substring(0, 30) + "..." : titulo;
        System.out.println(" SMS para " + nome + ": '" + mensagem + "' - Enviado para " + telefone);
    }

    @Override
    public boolean validarInscricao() {
        return ativo && nome != null && !nome.isEmpty() && telefone != null && telefone.length() >= 10;
    }

    @Override
    public String obterTipo() {
        return "Leitor por SMS";
    }

    public String getTelefone() { return telefone; }
}
