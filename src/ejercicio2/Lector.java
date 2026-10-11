package ejercicio2;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.*;

public class Lector {
    public static void main(String[] args) {
        Lector lector = new Lector();
        try {
            lector.enviarNumeroAEscritor();
        } catch (IOException e) {
            System.out.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera del proceso ha sido interrumpida: " + e.getMessage());
        }
    }

    public void enviarNumeroAEscritor() throws IOException, InterruptedException {
        System.out.print("Introduce un número: ");
        int numero = Entrada.entero();
        // Se prepara el proceso hijo. El directorio de trabajo debe ser la carpeta con las clases
        ProcessBuilder constructorEscritor = new ProcessBuilder("java", "ejercicio2.Escritor");
        constructorEscritor.directory(new File("out/production/ComunicacionEntreProcesos"));
        Process escritor = constructorEscritor.start();
        // Se envía el número a la entrada estándar del hijo. El número se escribe como texto y se cierra el
        // escritor, además vacía el buffer y envía los datos pendientes
        BufferedWriter haciaEscritor = new BufferedWriter(new OutputStreamWriter(escritor.getOutputStream()));
        haciaEscritor.write(String.valueOf(numero));
        haciaEscritor.newLine();
        haciaEscritor.flush();
        // Leemos los números que el hijo escribe por su salida estándar y se muestran
        BufferedReader salidaEscritor = new BufferedReader(new InputStreamReader(escritor.getInputStream()));
        String linea;
        while ((linea = salidaEscritor.readLine()) != null) {
            System.out.println(linea);
        }
        salidaEscritor.close();
        // Leemos los posibles errores del hijo, que salen por su salida de error
        BufferedReader erroresEscritor = new BufferedReader(new InputStreamReader(escritor.getErrorStream()));
        String lineaError;
        while ((lineaError = erroresEscritor.readLine()) != null) {
            System.err.println("Error del escritor: " + lineaError);
        }
        erroresEscritor.close();
        // Se espera a que el hijo termine y comprueba su código de salida que sea 0 que significa que terminó correctamente
        int codigoSalida = escritor.waitFor();
        if (codigoSalida != 0) {
            System.out.println("El escritor ha terminado con error. Código de salida: " + codigoSalida);
        }
    }
}