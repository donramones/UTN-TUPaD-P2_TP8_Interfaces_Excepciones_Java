
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class LeerArchivo {
    public static void main(String[] args) {
      String ruta = "TP8\\src\\ejercicio2\\archivo.txt";
      File archivo = new File(ruta);
      lecturaArchivo(archivo);
        
    }
    public static void lecturaArchivo(File archivo) {
        try (Scanner lector = new Scanner(archivo)) {
            System.out.println("Contenido del archivo:");
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                System.out.println(linea);
                
            }
            
                
            
        }catch (FileNotFoundException e) {
            System.out.println("Error: El archivo no se encontró en la ruta especificada.");
        }
    
    }
}


