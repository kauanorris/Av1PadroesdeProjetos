package Ex4.model;

import java.util.Date;

public class Pedido {
    private int id;
    private String cliente;
    private double valor;
    private Date data;

    public Pedido(int id, String cliente, double valor) {
        this.id = id;
        this.cliente = cliente;
        this.valor = valor;
        this.data = new Date();
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public double getValor() { return valor; }
    public Date getData() { return data; }

    @Override
    public String toString() {
        return String.format("Pedido #%d: %s - R$ %.2f", id, cliente, valor);
    }
}