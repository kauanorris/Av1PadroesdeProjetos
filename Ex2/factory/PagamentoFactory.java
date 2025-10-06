package Ex2.factory;

import Ex2.interfac.ProcessadorPagamento;
import Ex2.pagamento.PagamentoBoleto;
import Ex2.pagamento.PagamentoCartao;
import Ex2.pagamento.PagamentoPix;

import java.util.Date;
import java.util.Map;

public class PagamentoFactory {
    
    public enum TipoPagamento {
        CARTAO_CREDITO,
        BOLETO,
        PIX
    }
    
    public static ProcessadorPagamento criarProcessador(TipoPagamento tipo, Map<String, Object> parametros) {
        if (parametros == null) {
            throw new IllegalArgumentException("Parâmetros não podem ser nulos");
        }
        
        switch (tipo) {
            case CARTAO_CREDITO:
                return criarPagamentoCartao(parametros);
            
            case BOLETO:
                return criarPagamentoBoleto(parametros);
            
            case PIX:
                return criarPagamentoPix(parametros);
            
            default:
                throw new IllegalArgumentException("Tipo de pagamento não suportado: " + tipo);
        }
    }
    
    private static PagamentoCartao criarPagamentoCartao(Map<String, Object> parametros) {
        String numeroCartao = (String) parametros.get("numeroCartao");
        String nomeTitular = (String) parametros.get("nomeTitular");
        String dataValidade = (String) parametros.get("dataValidade");
        String cvv = (String) parametros.get("cvv");
        
        return new PagamentoCartao(numeroCartao, nomeTitular, dataValidade, cvv);
    }
    
    private static PagamentoBoleto criarPagamentoBoleto(Map<String, Object> parametros) {
        String codigoBarras = (String) parametros.get("codigoBarras");
        Date dataVencimento = (Date) parametros.get("dataVencimento");
        
        return new PagamentoBoleto(codigoBarras, dataVencimento);
    }
    
    private static PagamentoPix criarPagamentoPix(Map<String, Object> parametros) {
        String chavePix = (String) parametros.get("chavePix");
        String descricao = (String) parametros.get("descricao");
        
        return new PagamentoPix(chavePix, descricao);
    }
}
