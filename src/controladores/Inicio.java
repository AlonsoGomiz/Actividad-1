package controladores;

import java.io.FileWriter;
import java.io.IOException;

public class Inicio {

    public static void main(String[] args) {
    	 
        String alumno = "Alonso";
        String ciclo = "Grado Superior en Informática";
        String periodo = "2025 - 2027";

        try {
            FileWriter fichero = new FileWriter("certificado.txt");

            fichero.write("CERTIFICADO ACADÉMICO\n\n");
            fichero.write("Alumno: " + alumno + "\n");
            fichero.write("Ciclo Formativo: " + ciclo + "\n");
            fichero.write("Período Escolar: " + periodo + "\n");

            fichero.close();
            System.out.println("Certificado creado correctamente.");

        }  catch(IOException e) {
            System.out.println("Error al crear el fichero.");
        }
    }
}
