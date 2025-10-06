package Ex1.transportes;

public class TransporteTerrestre extends Transporte{
    private double distancia;
    private static final double impostoKM = 2.5;
    
    public TransporteTerrestre(double distancia, double imposto) {
        super("Terrestre", imposto);
        this.distancia = distancia;
    }
    
    @Override
    public double calcularImposto() {
        double custoTransporte = distancia * impostoKM;
        return custoTransporte * imposto;
    }
    
    @Override
    public double calcularTarifaTotal() {
        double custoTransporte = distancia * impostoKM;
        return custoTransporte + calcularImposto();
    }
    
    public double getDistancia() {
        return distancia;
    }

}
