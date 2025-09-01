package ejercicios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ud1TareaEvaluativa1Ejercicio2 {

	public static void main(String[] args) {
	    // Crear un objeto BufferedReader para leer el fichero original
	    try (BufferedReader br = new BufferedReader(new FileReader("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "original.txt"))) {
	        // Crear un objeto BufferedWriter para escribir el fichero resultante
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "resultante.txt"))) {
	            // Leer cada línea del fichero original
	            String linea = br.readLine();
	            while (linea != null) {
	                // Separar la línea en palabras usando el método split
	                String[] palabras = linea.split(" ");
	                // Recorrer cada palabra de la línea
	                for (String palabra : palabras) {
	                    // Comprobar si la palabra es palíndroma
	                    if (esPalindroma(palabra)) {
	                        // Escribir la palabra palíndroma en el fichero resultante
	                        bw.write(palabra);
	                        bw.newLine();
	                    }
	                }
	                // Leer la siguiente línea del fichero original
	                linea = br.readLine();
	            }
	        } catch (IOException e) {
	            System.out.println("Error al escribir el fichero resultante");
	        }
	    } catch (IOException e) {
	        System.out.println("Error al leer el fichero original");
	    }
	}

	// Método que recibe una cadena y devuelve true si es palíndroma, false si no lo es
	public static boolean esPalindroma(String cadena) {
	    // Crear un StringBuilder para almacenar la cadena invertida
	    StringBuilder sb = new StringBuilder();
	    // Recorrer la cadena de derecha a izquierda y añadir cada carácter al StringBuilder
	    for (int i = cadena.length() - 1; i >= 0; i--) {
	        char c = cadena.charAt(i);
	        sb.append(c);
	    }
	    // Obtener la cadena invertida como una cadena
	    String invertida = sb.toString();
	    // Devolver true si la cadena original y la invertida son iguales, false en caso contrario
	    return cadena.equals(invertida);
	}

}
