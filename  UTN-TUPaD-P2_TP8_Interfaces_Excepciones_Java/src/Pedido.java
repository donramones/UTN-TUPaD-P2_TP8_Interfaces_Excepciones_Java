
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class Pedido implements Pagable {
    
    private ArrayList<Producto> productos;
    private Cliente cliente;
    private Estado estado;
    
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = Estado.PROCESANDO;
    }
    public ArrayList<Producto> getPedidos() {
        return productos;
    }
    public void agregarProducto(Producto p){
        productos.add(p);
    }
    @Override
    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos){
            total += p.calcularTotal();
        }
        return total;
    }
    public void cambiarEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
        cliente.notificarCambioEstado(nuevoEstado.toString());
    }   
 
}
