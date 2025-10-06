package Ex1.factory;

import Ex1.transportes.*;

public class TransporteFactory {
    
    // Metodo principal para criar transportes
    public static Transporte criarTransporte(String tipo, Object... parametros) {
        switch (tipo.toUpperCase()) {
            case "TERRESTRE":
                return criarTerrestre(parametros);
            case "AÉREO":
                return criarAereo(parametros);
            case "MARÍTIMO":
                return criarMaritimo(parametros);
            default:
                throw new IllegalArgumentException("Tipo de transporte não suportado: " + tipo);
        }
    }
    
    private static Transporte criarTerrestre(Object... parametros) {
        if (parametros.length < 2) {
            throw new IllegalArgumentException("Terrestre requer: distancia, imposto");
        }
        double distancia = (Double) parametros[0];
        double imposto = (Double) parametros[1];
        return new TransporteTerrestre(distancia, imposto);
    }
    
    private static Transporte criarAereo(Object... parametros) {
        if (parametros.length < 3) {
            throw new IllegalArgumentException("Aéreo requer: peso, urgente, imposto");
        }
        double peso = (Double) parametros[0];
        boolean urgente = (Boolean) parametros[1];
        double imposto = (Double) parametros[2];
        return new TransporteAereo(peso, urgente, imposto);
    }
    
    private static Transporte criarMaritimo(Object... parametros) {
        if (parametros.length < 3) {
            throw new IllegalArgumentException("Marítimo requer: containers, cargaPerigosa, imposto");
        }
        int containers = (Integer) parametros[0];
        boolean cargaPerigosa = (Boolean) parametros[1];
        double imposto = (Double) parametros[2];
        return new TransporteMaritimo(containers, cargaPerigosa, imposto);
    }
    
    public static Transporte criarTerrestrePadrao(double distancia) {
        return new TransporteTerrestre(distancia, 0.12); // 12% imposto padrão
    }
    
    public static Transporte criarAereoPadrao(double peso, boolean urgente) {
        return new TransporteAereo(peso, urgente, 0.18); // 18% imposto padrão
    }
    
    public static Transporte criarMaritimoPadrao(int containers, boolean cargaPerigosa) {
        return new TransporteMaritimo(containers, cargaPerigosa, 0.15); // 15% imposto padrão
    }

}
  