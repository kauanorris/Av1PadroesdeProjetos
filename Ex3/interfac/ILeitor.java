package Ex3.interfac;

public interface ILeitor {
    void receberNoticia(String titulo, String topico);
    boolean validarInscricao();
    String obterTipo();
}