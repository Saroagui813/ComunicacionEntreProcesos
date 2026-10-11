package ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Escritor {
    private static final int CANTIDAD_NUMEROS = 10;
    public static void main(String[] args) {
        try {
            //Leemos el texto y lo metemos dentro de una variable String y lo cerramos
            BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
            String texto = lector.readLine();
            lector.close();
            //Como queremos un número lo pasamos a int
            int num = Integer.parseInt(texto);
            //Imprimimos los 10 siguientes números
            for (int i = num + 1; i <= num + CANTIDAD_NUMEROS; i++) {
                System.out.println(i);
            }
        //Salta error al leer la entrada
        } catch (IOException e) {
            System.err.println("Error de entrada: " + e.getMessage());
            //Termina el proceso con el código de salida 1 como waitFor(), que devuelve uno si ha habido un error
            System.exit(1);
        //Salta error si lo que hemos escrito no se puede transformar en entero
        } catch (NumberFormatException e) {
            System.err.println("No se ha recibido un número válido: " + e.getMessage());
            //Termina el proceso con el código de salida 1 como waitFor(), que devuelve uno si ha habido un error
            System.exit(1);
        }
    }
}
