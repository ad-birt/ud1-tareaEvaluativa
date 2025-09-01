package ejercicios;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ud1TareaEvaluativa1Ejercicio1 {

    public static void main(String[] args) {
        // Ruta del fichero de entrada
        String ficheroEntrada = "." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "entrada.txt";
        // Ruta del fichero de salida
        String ficheroSalida = "." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "salida.txt";
        // Objeto para leer el fichero de entrada
        FileReader fr = null;
        // Objeto para escribir el fichero de salida
        FileWriter fw = null;
        // Array para almacenar los caracteres leídos
        char[] array = new char[1024];
        // Variable para contar el número de caracteres leídos
        int n = 0;
        try {
            // Abrir el fichero de entrada
            fr = new FileReader(ficheroEntrada);
            // Abrir el fichero de salida
            fw = new FileWriter(ficheroSalida);
            // Variable para almacenar el carácter leído
            int c;
            // Leer el fichero de entrada carácter a carácter y guardarlos en el array
            while ((c = fr.read()) != -1 && n < array.length) {
                array[n] = (char) c;
                n++;
            }
            // Recorrer el array en orden inverso y escribir los caracteres en el fichero de salida
            for (int i = n - 1; i >= 0; i--) {
                fw.write(array[i]);
            }
        } catch (IOException e) {
            // Mostrar el error en caso de que ocurra una excepción
            System.out.println("Error: " + e.getMessage());
        } finally {
            // Cerrar los recursos en un bloque finally
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar los recursos: " + e.getMessage());
            }
        }
    }
}

