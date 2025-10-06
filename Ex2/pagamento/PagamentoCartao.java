package Ex2.pagamento;

import Ex2.interfac.ProcessadorPagamento;

public class PagamentoCartao implements ProcessadorPagamento {
    private String numeroCartao;
    private String nomeTitular;
    private String dataValidade;
    private String cvv;

    public PagamentoCartao(String numeroCartao, String nomeTitular, 
                          String dataValidade, String cvv) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.dataValidade = dataValidade;
        this.cvv = cvv;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$ " + valor + " via Cartão de Crédito");
        System.out.println("Cartão: " + mascararNumeroCartao(numeroCartao));
        System.out.println("Titular: " + nomeTitular);
    
    }

    @Override
    public boolean validarPagamento() {
        return numeroCartao != null && numeroCartao.length() == 16 &&
               nomeTitular != null && !nomeTitular.isEmpty() &&
               dataValidade != null && dataValidade.matches("\\d{2}/\\d{2}") &&
               cvv != null && cvv.length() == 3;
    }

    @Override
    public String obterTipo() {
        return "CARTAO_CREDITO";
    }
    
    private String mascararNumeroCartao(String numeroCartao) {
        if (numeroCartao == null || numeroCartao.length() < 8) {
            return numeroCartao;
        }
        return "****.****.****." + numeroCartao.substring(12);
    }
    
    public String getNumeroCartao() {
        return mascararNumeroCartao(numeroCartao);
    }
    
    public String getNomeTitular() {
        return nomeTitular;
    }
}