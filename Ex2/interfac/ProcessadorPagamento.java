package Ex2.interfac;

public interface ProcessadorPagamento {
    void processarPagamento(double valor);
    boolean validarPagamento();
    String obterTipo();
}