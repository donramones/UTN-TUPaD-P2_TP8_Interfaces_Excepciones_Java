/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class TarjetaCredito implements Pago {
    
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando Pago con Tarjeta. Monto: "+monto);
    }
    
    
    
}
