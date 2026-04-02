package modelo;

public class Compra {

    private String producto;
    private double valorUnitario;
    private int cantidad;
    private double total;
    private double descuento;
    private double totalFinal;

    public Compra(String producto, double valorUnitario, int cantidad) {
        this.producto = producto;
        this.valorUnitario = valorUnitario;
        this.cantidad = cantidad;
        this.total = valorUnitario * cantidad;
    }

    public void calcularDescuento(String tipo) {
        switch (tipo.toUpperCase()) {
            case "A": descuento = total * 0.40; break;
            case "B": descuento = total * 0.20; break;
            case "C": descuento = total * 0.10; break;
            default:  descuento = 0;            break;
        }
        this.totalFinal = total - descuento;
    }

    public String getProducto()      { return producto; }
    public double getValorUnitario() { return valorUnitario; }
    public int getCantidad()         { return cantidad; }
    public double getTotal()         { return total; }
    public double getDescuento()     { return descuento; }
    public double getTotalFinal()    { return totalFinal; }
}
