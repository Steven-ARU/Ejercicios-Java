/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.composicion;

/**
 *
 * @author ASUS
 */
public class Factura {
    private int numeroFactura;
    private DetalleFactura detalle; 

    public Factura() {
    }

    public Factura(int numeroFactura, String producto, double subtotal) {
        this.numeroFactura = numeroFactura;
        this.detalle = new DetalleFactura(producto, subtotal);
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public DetalleFactura getDetalle() {
        return detalle;
    }

    public void setDetalle(DetalleFactura detalle) {
        this.detalle = detalle;
    }
    
    public void mostrarFactura(){
        System.out.println("Factura # " + this.numeroFactura + " Producto: " + detalle.getProducto() + " Total: $" + detalle.getSubtotal());
    }
    
}
