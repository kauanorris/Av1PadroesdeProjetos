package Ex3.interfac;

import java.util.Map;

public interface ISistemaNoticias {
    void inscrever(ILeitor leitor, String topico);
    void publicarNoticia(String titulo, String topico);
    boolean validarPublicacao(String topico);
    Map<String, Integer> obterEstatisticas();
}