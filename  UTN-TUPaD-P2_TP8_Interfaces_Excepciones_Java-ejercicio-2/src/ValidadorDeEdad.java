
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class ValidadorDeEdad {
    
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese una edad: ");
        int edad= lector.nextInt();
        try{
            validarEdad(edad);
        }catch(EdadInvalidaException e){
            System.out.println(e.getMessage());
        }
    }
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("Error: La edad no puede ser negativa.");
        }else if (edad > 120) {
            throw new EdadInvalidaException("Error: La edad no puede ser mayor a 120.");
        }else {
            System.out.println("Edad válida: " + edad);
        }
    }
    
    
}
