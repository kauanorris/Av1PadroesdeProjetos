package Ex2;

import Ex2.factory.PagamentoFactory;
import Ex2.interfac.ProcessadorPagamento;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Main {
    
    public static void realizarPagamento(PagamentoFactory.TipoPagamento tipo, 
                                       double valor, 
                                       Map<String, Object> dadosPagamento) {
        try {
            ProcessadorPagamento processador = PagamentoFactory.criarProcessador(tipo, dadosPagamento);
            
            if (processador.validarPagamento()) {
                processador.processarPagamento(valor);
                System.out.println("Pagamento via " + processador.obterTipo() + " realizado com sucesso!");
            } else {
                System.out.println("Falha na validação do pagamento via " + processador.obterTipo());
            }
            
        } catch (Exception e) {
            System.out.println(" Erro ao processar pagamento: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== PLATAFORMA DE PAGAMENTOS ===\n");
        
        // Pagamento com Cartão de Crédito
        System.out.println("1. Pagamento com Cartão de Crédito:");
        Map<String, Object> dadosCartao = new HashMap<>();
        dadosCartao.put("numeroCartao", "1234567812345678");
        dadosCartao.put("nomeTitular", "João Silva");
        dadosCartao.put("dataValidade", "12/25");
        dadosCartao.put("cvv", "123");
        
        realizarPagamento(PagamentoFactory.TipoPagamento.CARTAO_CREDITO, 150.50, dadosCartao);
        
        System.out.println("\n2. Pagamento com Boleto:");
        // Pagamento com Boleto
        Map<String, Object> dadosBoleto = new HashMap<>();
        dadosBoleto.put("codigoBarras", "00193373700000001000500940144816060680935031");
        dadosBoleto.put("dataVencimento", new Date(System.currentTimeMillis() + 86400000 * 3)); // 3 dias
        
        realizarPagamento(PagamentoFactory.TipoPagamento.BOLETO, 200.00, dadosBoleto);
        
        System.out.println("\n3. Pagamento com PIX:");
        // Pagamento com PIX
        Map<String, Object> dadosPix = new HashMap<>();
        dadosPix.put("chavePix", "joao.silva@email.com");
        dadosPix.put("descricao", "Pagamento serviço");
        
        realizarPagamento(PagamentoFactory.TipoPagamento.PIX, 75.30, dadosPix);
        
        System.out.println("\n4. Teste com dados inválidos:");
        // Teste com dados inválidos
        Map<String, Object> dadosInvalidos = new HashMap<>();
        dadosInvalidos.put("numeroCartao", "1234"); // número inválido
        dadosInvalidos.put("nomeTitular", "João");
        dadosInvalidos.put("dataValidade", "12/25");
        dadosInvalidos.put("cvv", "1");
        
        realizarPagamento(PagamentoFactory.TipoPagamento.CARTAO_CREDITO, 100.00, dadosInvalidos);
    }
}