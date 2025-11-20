
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class CadenaANumero {
    
    public static void main(String[] args) {
    System.out.println("2: Conversión de cadena a número.");
    Scanner scanner = new Scanner(System.in);
    System.out.print("Introduce un número como texto: ");
    String texto = scanner.nextLine();
    conversionSegura(texto);
    }
    public static void conversionSegura(String texto) {  
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("¡Éxito! El texto se convirtió a número: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: El texto introducido (" + texto + ") no es un formato numérico válido.");
        }
    }
    
    
    
    
}
