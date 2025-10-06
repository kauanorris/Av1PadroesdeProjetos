package Ex1.transportes;

public class TransporteMaritimo extends Transporte {
    private int containers;
    private boolean cargaPerigosa;
    private static final double impostoContainer = 500.0;
    private static final double importoMar = 0.2;
    
    public TransporteMaritimo(int containers, boolean cargaPerigosa, double imposto) {
        super("Maritimo", imposto);
        this.containers = containers;
        this.cargaPerigosa = cargaPerigosa;
    }
    
    @Override
    public double calcularImposto() {
        double custoTransporte = containers * impostoContainer;
        if (cargaPerigosa) {
            custoTransporte *= (1 + importoMar);
        }
        return custoTransporte * imposto;
    }
    
    @Override
    public double calcularTarifaTotal() {
        double custoTransporte = containers * impostoContainer;
        if (cargaPerigosa) {
            custoTransporte *= (1 + importoMar);
        }
        return custoTransporte + calcularImposto();
    }
    
    public int getContainers() {
        return containers;
    }
    
    public boolean isCargaPerigosa() {
        return cargaPerigosa;
    }

}
