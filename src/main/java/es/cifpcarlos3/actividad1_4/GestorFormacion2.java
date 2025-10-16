package es.cifpcarlos3.actividad1_4;

import es.cifpcarlos3.actividad1_4.vo.Ciclo;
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

        FamiliaProfesional fp = null;
        Grado grado = null;
        Ciclo ciclo;
        String linea;
        try(BufferedReader br = new BufferedReader(new FileReader(familias));
            BufferedReader br2 = new BufferedReader(new FileReader(grados));
            BufferedReader br3 = new BufferedReader(new FileReader(ciclos))){
            while((linea = br.readLine()) != null) {
                linea = linea.trim();
                if(linea.startsWith(cod_familia)) {
                    String[] familia_datos = linea.trim().split("=");
                    fp = new FamiliaProfesional(familia_datos[0], familia_datos[1]);
                    System.out.println(fp);
                }
            }
            while((linea = br2.readLine()) != null) {
                linea = linea.trim();
                if(linea.startsWith(cod_grado)) {
                    String[] grado_datos = linea.trim().split("#");
                    grado = new Grado(grado_datos[0], grado_datos[1], grado_datos[2]);
                    System.out.println(grado);
                }
            }

            while((linea = br3.readLine()) != null) {
                linea = linea.trim();
                if(linea.startsWith("'"+cod_familia) && linea.endsWith(cod_grado+"'")) {
                    String[] ciclo_datos = linea.trim().split(", ");
                    for (int i = 0; i < ciclo_datos.length; i++) {
                        ciclo_datos[i] = quitarComilllas(ciclo_datos[i]);
                    }
                    ciclo = new Ciclo(ciclo_datos[0], ciclo_datos[1], ciclo_datos[2], fp, grado);
                    System.out.println(ciclo);
                }
            }
        }catch (IOException e){
            System.err.println("Fichero no encontrado");
        }
    }

    public static String quitarComilllas(String linea){
        if (linea.startsWith("'")) {
            linea = linea.substring(1, linea.length()-1);
        }
        return linea;
    }
}