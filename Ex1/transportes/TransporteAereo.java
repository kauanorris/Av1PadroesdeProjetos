package Ex1.transportes;

public class TransporteAereo extends Transporte {
    private double peso;
    private boolean urgente;
    private static double impostoPeso = 10.0;
    private static double impostoUrgencia= 0.3; 

    public TransporteAereo(double peso, boolean urgente, double imposto) {
        super("Aereo", imposto);
        this.peso = peso;
        this.urgente = urgente;
    }

    @Override 
    public double calcularImposto() {
        double custoTransporte = peso * impostoPeso;
        if (urgente) {
            custoTransporte *= (1 + impostoUrgencia);
        }
        return custoTransporte * imposto;
    }

    @Override 
    public double calcularTarifaTotal(){
        double custoTransporte = peso * impostoPeso;
        if (urgente) {
            custoTransporte *= (1 + impostoUrgencia);
        }
        return custoTransporte + calcularImposto();
    }

    public double getPeso() {
        return peso;
    }
    
    public boolean isUrgente() {
        return urgente;
    }

}




