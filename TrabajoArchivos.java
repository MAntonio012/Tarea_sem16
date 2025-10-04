import java.io.*; // Importar librerías necesarias

public class TrabajoArchivos {
    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "mis_notas.txt";

        // =============================
        // ESCRITURA DE ARCHIVO DE TEXTO
        // =============================
        try {
            // FileWriter permite escribir en el archivo
            FileWriter archivo = new FileWriter(nombreArchivo);
            // PrintWriter facilita la escritura de texto
            PrintWriter escritor = new PrintWriter(archivo);

            // Escribimos tres líneas de texto
            escritor.println("Reflexión 1: Aprendí a manejar archivos en Java.");
            escritor.println("Reflexión 2: Comprendí cómo usar FileWriter y BufferedReader.");
            escritor.println("Reflexión 3: Seguir practicando mejora mi lógica de programación.");

            // Cerramos el archivo para guardar los cambios
            escritor.close();

            System.out.println("Archivo 'mis_notas.txt' creado y escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

        // ============================
        // LECTURA DE ARCHIVO DE TEXTO
        // ============================
        try {
            // FileReader abre el archivo
            FileReader archivoLectura = new FileReader(nombreArchivo);
            // BufferedReader permite leer línea por línea
            BufferedReader lector = new BufferedReader(archivoLectura);

            String linea;
            System.out.println("Leyendo contenido del archivo:\n");
            // Leemos cada línea hasta que no haya más
            while ((linea = lector.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            // Cerramos el lector
            lector.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}