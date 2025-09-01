package ejercicios;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

public class Ud1TareaEvaluativa1Ejercicio3 {

    public static void main(String[] args) {
        
        // Crear un objeto File con el nombre del fichero
        File fichero = new File("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "prueba.zip");
        
        // Comprobar si el fichero existe y se puede leer
        if (fichero.exists() && fichero.canRead()) {
            // Crear un array de bytes con la secuencia esperada
            byte[] secuencia = {80, 75, 3, 4};
            
            // Crear un objeto FileInputStream para leer el fichero
            try (FileInputStream fis = new FileInputStream(fichero)) {
                // Leer los primeros cuatro bytes del fichero
                byte[] cabecera = new byte[4];
                fis.read(cabecera);
                
                // Comparar los bytes leídos con la secuencia esperada
                if (Arrays.equals(cabecera, secuencia)) {
                    // Si son iguales, el fichero es un ZIP válido
                    System.out.println("El fichero es un ZIP válido.");
                } else {
                    // Si no son iguales, el fichero no es un ZIP válido
                    System.out.println("El fichero nombre no es un ZIP válido.");
                }
            } catch (IOException e) {
                // Si ocurre algún error al leer el fichero, mostrar el mensaje de excepción
                System.out.println("Error al leer el fichero: " + e.getMessage());
            }
        } else {
            // Si el fichero no existe o no se puede leer, mostrar un mensaje de error
            System.out.println("El fichero no existe o no se puede leer.");
        }
    }
}
