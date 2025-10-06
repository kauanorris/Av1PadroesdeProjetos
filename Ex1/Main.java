package Ex1;

import Ex1.transportes.*;
import Ex1.factory.TransporteFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA COM FACTORY PATTERN ===\n");
        
        // Criando transportes usando a Factory
        Transporte[] transportes = {
            // Usando método principal com todos os parâmetros
            TransporteFactory.criarTransporte("TERRESTRE", 150.0, 0.12),
            TransporteFactory.criarTransporte("AÉREO", 45.5, true, 0.18),
            TransporteFactory.criarTransporte("MARÍTIMO", 3, true, 0.15),
            
            // Usando métodos convenience com impostos padrão
            TransporteFactory.criarTerrestrePadrao(80.0),
            TransporteFactory.criarAereoPadrao(20.0, false),
            TransporteFactory.criarMaritimoPadrao(2, false)
        };
        
        // Exibindo resultados
        double totalImpostos = 0;
        double totalTarifas = 0;
        
        System.out.println("=== DETALHES DAS ENTREGAS ===");
        for (Transporte transporte : transportes) {
            double imposto = transporte.calcularImposto();
            double tarifaTotal = transporte.calcularTarifaTotal();
            
            totalImpostos += imposto;
            totalTarifas += tarifaTotal;
            
            System.out.printf("%-8s | Imposto: R$ %7.2f | Tarifa Total: R$ %8.2f%n",
                transporte.getTipo(), imposto, tarifaTotal);
            
            // Demonstração de métodos específicos
            if (transporte instanceof TransporteAereo) {
                TransporteAereo a = (TransporteAereo) transporte;
                System.out.printf("           → Peso: %.1f kg, Urgente: %s%n", 
                    a.getPeso(), a.isUrgente() ? "Sim" : "Não");
            }
            // Adicione as outras verificações conforme necessário
        }
        
        System.out.println("\n=== RESUMO FINAL ===");
        System.out.printf("Total de Impostos: R$ %.2f%n", totalImpostos);
        System.out.printf("Total das Tarifas: R$ %.2f%n", totalTarifas);
        System.out.printf("Número de Transportes: %d%n", transportes.length);
        
        // Demonstração de tratamento de erro
        System.out.println("\n=== TESTANDO ERROS ===");
        try {
            TransporteFactory.criarTransporte("INVALIDO", 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}