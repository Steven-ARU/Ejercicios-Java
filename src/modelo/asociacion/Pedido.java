/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.asociacion;

/**
 *
 * @author ASUS
 */
public class Pedido {
    private int numeroPedido;
    private Cliente cliente; 

    public Pedido() {
    }

    public Pedido(int numeroPedido, Cliente cliente) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public void mostrarPedido(){
        System.out.println("Pedido # " + this.numeroPedido + " esta asociaciado a la cliente  " + cliente.getNombre());
    }
    
}
