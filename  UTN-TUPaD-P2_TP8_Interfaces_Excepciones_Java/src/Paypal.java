/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class Paypal implements PagoConDescuento{
    private final double descuento = 0.10;
    
    @Override
    public void aplicarDescuento(double monto) {
        System.out.println("Aplicando descuento: "+ monto + " menos el 10% es " + (monto * (1-descuento)));
    }
    
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando Pago con Descuento.");
        System.out.println("Monto original: "+ monto);
        System.out.println("Pagando " +  (monto * (1-descuento)));
    }
    
    
    
    
}
