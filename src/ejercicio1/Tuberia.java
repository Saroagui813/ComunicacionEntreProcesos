package ejercicio1;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.*;

public class Tuberia {
    public static void main(String[] args) {
        Tuberia tuberia = new Tuberia();
        try {
            tuberia.procesoTuberia();
        } catch (IOException e) {
            System.out.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera ha sido interrumpida: " + e.getMessage());
        }
    }

    public void procesoTuberia() throws IOException, InterruptedException {
        System.out.print("Primer comando: ");
        String comando1 = Entrada.cadena();
        System.out.print("Segundo comando: ");
        String comando2 = Entrada.cadena();
        ProcessBuilder constructorPrimerProceso = new ProcessBuilder("cmd", "/C", comando1);
        Process primerProceso = constructorPrimerProceso.start();
        ProcessBuilder constructorSegundoProceso = new ProcessBuilder("cmd", "/C", comando2);
        Process segundoProceso = constructorSegundoProceso.start();
        BufferedReader br = new BufferedReader(new InputStreamReader(primerProceso.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(segundoProceso.getOutputStream()));
        String linea;
        while ((linea = br.readLine()) != null) {
            bw.write(linea);
            bw.newLine();
        }
        bw.flush();
        br.close();
        bw.close();

        BufferedReader br2 = new BufferedReader(new InputStreamReader(segundoProceso.getInputStream()));
        String resultado;
        while ((resultado = br2.readLine()) != null) {
            System.out.println(resultado);
        }
        br2.close();
        primerProceso.waitFor();
        segundoProceso.waitFor();
        System.out.println("--------");
        System.out.println("Se ha finalizado el proceso correctamente");
    }

}
