package Persistencia;
import Modelo.*;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class IORegistroAsistencia {
    private static IORegistroAsistencia instance;
    private IORegistroAsistencia() {

    }
    public static IORegistroAsistencia getInstance() {
        if (instance ==  null){
            instance = new IORegistroAsistencia();
        }
        return instance;
    }
    private String generarNombreArchivo (boolean ingreso){
        DateTimeFormatter formato =  DateTimeFormatter.ofPattern("dd_MM_yyyy");
        String fecha= LocalDate.now().format(formato);
        if (ingreso){
            return "Ingreso_Empleados_Fecha_"+ fecha + ".txt";
        }
        return "Salida_Empleados_Fecha_"+ fecha + ".txt";
    }
    public void guardarRegistro(RegistroAsistencia registro){
        String archivo = generarNombreArchivo(registro.isIngreso());
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(registro.generarLineaRegistros());
            bw.newLine();
        }catch (IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
    public void leerArchivo (boolean ingreso){
        String archivo = generarNombreArchivo(ingreso);
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = br.readLine())!= null){
                System.out.println(linea);
            }
        }catch (IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
