package ejercicios;
import java.io.*;

public class Ud1TareaEvaluativa1Ejercicio4a {

    public static void main(String[] args) {
        // Crear el fichero aleatorio Marvel.dat
        try (RandomAccessFile raf = new RandomAccessFile("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "Marvel.dat", "rw")) {
            // Crear el array con los datos de los personajes
            int [] ids= {1, 2, 3, 4, 5, 6, 7};
            String[] dnis= {"01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F"};
            String[] noms= {"Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin"};
            String[] identidades = {"Peter Parker", "Norman Osborn", "Ororo Munroe","James Howlett", "Raven Darkholme", "Tony Stark", "Zhang Tong"};
            String[] tipos = {"heroe","villano","heroe","heroe","villano","heroe","villano"};
            int[] pesos = {76,84,66,136,78,102,70};
            int[] alturas = {178,183,156,152,177,182,188};
            // Recorrer el array con un bucle for
            for (int i = 0; i < ids.length; i++) {
                // Obtener los datos de un personaje del array
                int id = ids[i];
                String dni = dnis[i];
                String nombre = noms[i];
                String identidad = identidades[i];
                String tipo = tipos[i];
                int peso = pesos[i];
                int altura = alturas[i];
                // Escribir los datos en el fichero aleatorio, usando el id como posición
                raf.seek((id - 1) * 72); // Cada registro ocupa 72 bytes
                raf.writeInt(id); // Escribir el id (4 bytes)
                raf.writeChars(String.format("%-9s", dni)); // Escribir el dni (18 bytes)
                raf.writeChars(String.format("%-10s", nombre)); // Escribir el nombre (20 bytes)
                raf.writeChars(String.format("%-20s", identidad)); // Escribir la identidad secreta (40 bytes)
                raf.writeChars(String.format("%-10s", tipo)); // Escribir el tipo (20 bytes)
                raf.writeInt(peso); // Escribir el peso (4 bytes)
                raf.writeInt(altura); // Escribir la altura (4 bytes)
            }
            // Mostrar un mensaje de éxito
            System.out.println("La carga de datos se ha realizado satisfactoriamente.");
        } catch (IOException e) {
            // Mostrar un mensaje de error
            System.out.println("Ha ocurrido un error al crear o escribir en el fichero Marvel.dat.");
        }
    }
}