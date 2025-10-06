package Ex2.pagamento;

import Ex2.interfac.ProcessadorPagamento;

public class PagamentoPix implements ProcessadorPagamento {
    private String chavePix;
    private String descricao;

    public PagamentoPix(String chavePix, String descricao) {
        this.chavePix = chavePix;
        this.descricao = descricao;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$ " + valor + " via PIX");
        System.out.println("Chave PIX: " + chavePix);
        System.out.println("Descrição: " + descricao);
        
    }

    @Override
    public boolean validarPagamento() {
        return chavePix != null && !chavePix.isEmpty() &&
               isValidChavePix(chavePix);
    }

    @Override
    public String obterTipo() {
        return "PIX";
    }
    
    private boolean isValidChavePix(String chave) {
        return chave.contains("@") || // email
               chave.matches("\\+55\\d{2}9\\d{8}") || // telefone
               chave.matches("\\d{11,14}") || // CPF/CNPJ
               chave.matches("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}"); // chave aleatória
    }
    
    public String getChavePix() {
        return chavePix;
    }
    
    public String getDescricao() {
        return descricao;
    }
}