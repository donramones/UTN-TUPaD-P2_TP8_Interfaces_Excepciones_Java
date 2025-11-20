
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author rivar
 */
public class LeerConBufferReader {
    public static void main(String[] args) throws IOException {
        String ruta = "UTN-TUPaD-P2_TP8_Interfaces_Excepciones_Java\\ UTN-TUPaD-P2_TP8_Interfaces_Excepciones_Java-ejercicio-2\\src\\archivoTesting.txt";
        lecturaConRecursos(ruta);    
    }
    public static void lecturaConRecursos(String ruta) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            System.out.println("Leyendo archivo con BufferedReader y try-with-resources:");
            String linea;
            while ((linea = br.readLine()) != null){
                System.out.println(linea);
            }
                
        }catch (IOException e) {
            System.out.println("Error de lectura/escritura (I/O).");
            System.out.println("Mensaje: " + e.getMessage());
        }
    }
    
    
}
