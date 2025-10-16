package es.cifpcarlos3.actividad1_4;

import es.cifpcarlos3.actividad1_4.vo.FamiliaProfesional;
import es.cifpcarlos3.actividad1_4.vo.Grado;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class GestorFormacion2 {
    public static void main(String[] args) {
        if(args.length != 2){
            System.out.println("Debes introducir dos argumentos");
            System.exit(0);
        }
        String cod_familia = args[0];
        String cod_grado = args[1];

        File familias = new File("./src/main/java/es/cifpcarlos3/actividad1_4/familia_profesional.dat");
        File grados = new File("./src/main/java/es/cifpcarlos3/actividad1_4/grados.csv");
        File ciclos = new File("./src/main/java/es/cifpcarlos3/actividad1_4/informacion_ciclos.txt");

        FamiliaProfesional fp;
        String linea;
        try(BufferedReader br = new BufferedReader(new FileReader(familias))){
            while((linea = br.readLine()) != null) {
                linea = linea.trim();
                if(linea.startsWith(cod_grado)) {
                    String[] familia_datos = linea.split("=");
                    fp = new FamiliaProfesional(familia_datos[0], familia_datos[1]);
                    System.out.println(fp);
                }
            }
        }catch (IOException e){
            System.err.println("Fichero no encontrado");
        }

        Grado grado;
        try(BufferedReader br = new BufferedReader(new FileReader(grados))){
            while((linea = br.readLine()) != null) {
                linea = linea.trim();
                if(linea.startsWith(cod_grado)) {
                    String[] grado_datos = linea.split("#");
                    grado = new Grado(grado_datos[0], grado_datos[1], grado_datos[2]);
                    System.out.println(grado);
                }
            }
        }catch (IOException e){
            System.err.println("Fichero no encontrado");
        }

    }
}