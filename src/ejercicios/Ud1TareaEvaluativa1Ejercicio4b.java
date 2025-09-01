package ejercicios;

import java.io.*;
import java.util.Scanner;

public class Ud1TareaEvaluativa1Ejercicio4b {

	 public static void main(String[] args) {
	        // Crear un objeto Scanner para leer los datos por consola
	        Scanner sc = new Scanner(System.in);
	        // Pedir al usuario que introduzca el dni
	        System.out.print("Introduce el dni del personaje: ");
	        String dni = sc.next();
	        // Pedir al usuario que introduzca el peso del último mes
	        System.out.print("Introduce el peso del último mes del personaje: ");
	        int pesoUltimoMes = sc.nextInt();
	        // Cerrar el scanner
	        sc.close();
	        // Abrir el fichero aleatorio Marvel.dat
	        try (RandomAccessFile raf = new RandomAccessFile("Marvel.dat", "rw")) {
	            // Recorrer el fichero hasta encontrar el personaje o llegar al final
	            while (raf.getFilePointer() < raf.length()) {
	                // Saltar el id del personaje (4 bytes)
	                raf.skipBytes(4);
	                // Leer el dni del personaje (18 bytes)
	                String dniPersonaje = "";
	                for (int i = 0; i < 9; i++) {
	                    dniPersonaje += raf.readChar();
	                }
	                // Comprobar si el dni coincide con el buscado
	                if (dniPersonaje.equals(dni)) {
	                    // Leer el nombre del personaje (20 bytes)
	                    String nombre = "";
	                    for (int j = 0; j < 10; j++) { // Usar j en lugar de i
	                        nombre += raf.readChar();
	                    }
	                    // Leer la identidad secreta del personaje (40 bytes)
	                    String identidad = "";
	                    for (int j = 0; j < 20; j++) { // Usar j en lugar de i
	                        identidad += raf.readChar();
	                    }
	                    // Saltar el tipo del personaje (20 bytes)
	                    raf.skipBytes(20);
	                    // Leer el peso actual del personaje (4 bytes)
	                    int pesoActual = raf.readInt();
	                    // Saltar la altura del personaje (4 bytes)
	                    raf.skipBytes(4);
	                    // Calcular la diferencia de peso entre el último mes y el actual
	                    int diferenciaPeso = pesoUltimoMes - pesoActual;
	                    // Mostrar el nombre del personaje y la diferencia de peso
	                    System.out.println("El personaje " + nombre + " (" + identidad + ") ha ");
	                    if (diferenciaPeso > 0) {
	                        System.out.println("adelgazado " + diferenciaPeso + " kilos.");
	                    } else if (diferenciaPeso < 0) {
	                        System.out.println("engordado " + (-diferenciaPeso) + " kilos.");
	                    } else {
	                        System.out.println("mantenido su peso.");
	                    }
	                    // Actualizar el peso del personaje en el fichero
	                    raf.seek(raf.getFilePointer() - 4); // Retroceder 4 bytes para sobreescribir el peso
	                    raf.writeInt(pesoUltimoMes); // Escribir el nuevo peso
	                    break; // Salir del bucle
	                } else {
	                    // Saltar los datos del personaje que no coinciden con el buscado
	                    raf.skipBytes(68); // Saltar 68 bytes (nombre, identidad, tipo, peso y altura)
	                }
	            }
	            // Si se ha llegado al final del fichero sin encontrar el personaje, mostrar un mensaje de error
	            if (raf.getFilePointer() == raf.length()) {
	                System.out.println("Error: no existe ningún personaje con ese dni.");
	            }
	        } catch (IOException e) {
	            // Mostrar un mensaje de error al abrir o leer el fichero
	            System.out.println("Error: ha ocurrido un problema al abrir o leer el fichero Marvel.dat.");
	        }
	    }

}