package Examen;

/**
 * Clase principal Alquiler.
 * 
 * Esta clase contiene el método {@code main} desde el cual se crea
 * un objeto de tipo {@link Vehiculo} y se muestra su información
 * por consola.
 * 
 * Se utiliza como punto de entrada de la aplicación.
 */
public class Alquiler {

    /**
     * Método principal de la aplicación.
     * 
     * Crea una instancia de la clase {@link Vehiculo} con datos de ejemplo
     * y muestra su contenido utilizando el método {@code toString()}.
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        // Creación de un objeto Vehiculo con matrícula, marca, propietario y precio
        Vehiculo vehiculo1 = new Vehiculo("1234 AAA", "Examen", "Chiqui", 19.12);

        // Muestra por pantalla la información del vehículo
        System.out.println(vehiculo1.toString());
    }
}

