package Ex5.model.documento;

public interface Documento extends Cloneable {
    Documento clone();
    String getNome();
    void personalizar(String cores, String fontes, String logotipo);
    String gerarConteudo();
    void exibir();
}