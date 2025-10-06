package Ex1.transportes;

public abstract class Transporte {
    public String tipo;
    public double imposto;

    public Transporte(String tipo, double imposto){
        this.tipo = tipo;
        this.imposto = imposto;
    }

    //Metodo abstrato para ser implementado pelas subclasses dos transportes 
    public abstract double calcularImposto();
    public abstract double calcularTarifaTotal();

    //Conceitos comuns para os transportes 
    public String getTipo(){
        return tipo;
    }

    public double getImposto(){
        return imposto;
    }

    public void setImposto(double imposto){
        this.imposto = imposto;
    }

}
