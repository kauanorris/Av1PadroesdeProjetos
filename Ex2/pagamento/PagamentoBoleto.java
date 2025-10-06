package Ex2.pagamento;

import Ex2.interfac.ProcessadorPagamento;

import java.text.SimpleDateFormat;
import java.util.Date;

public class PagamentoBoleto implements ProcessadorPagamento {
    private String codigoBarras;
    private Date dataVencimento;

    public PagamentoBoleto(String codigoBarras, Date dataVencimento) {
        this.codigoBarras = codigoBarras;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$ " + valor + " via Boleto Bancário");
        System.out.println("Código de barras: " + codigoBarras);
        System.out.println("Vencimento: " + formatarData(dataVencimento));
        
    }

    @Override
    public boolean validarPagamento() {
        return codigoBarras != null && codigoBarras.length() == 44 &&
               dataVencimento != null && !dataVencimento.before(new Date());
    }

    @Override
    public String obterTipo() {
        return "BOLETO";    
    }
    
    private String formatarData(Date data) {
        if (data == null) return "N/A";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(data);
    }
    
    public String getCodigoBarras() {
        return codigoBarras;
    }
    
    public Date getDataVencimento() {
        return dataVencimento;
    }
}