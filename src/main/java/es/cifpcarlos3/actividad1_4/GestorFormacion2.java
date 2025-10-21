package es.cifpcarlos3.actividad1_4;

import es.cifpcarlos3.actividad1_4.vo.Ciclo;
import es.cifpcarlos3.actividad1_4.vo.FamiliaProfesional;
import es.cifpcarlos3.actividad1_4.vo.Grado;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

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
        File archivo = new File("./src/main/java/es/cifpcarlos3/actividad1_4/lista_ciclos.ser");

        FamiliaProfesional fp = null;
        Grado grado = null;
        Ciclo ciclo;
        List<Ciclo> lista_ciclos = new ArrayList<>();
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
                        ciclo_datos[i] = quitarComillas(ciclo_datos[i]);
                    }
                    ciclo = new Ciclo(ciclo_datos[0], ciclo_datos[1], ciclo_datos[2], fp, grado);
                    lista_ciclos.add(ciclo);
                    System.out.println(ciclo);
                }
            }
        }catch (IOException e){
            System.err.println("Fichero no encontrado");
        }

        if(archivo.exists()){
            archivo.delete();
            assert fp != null;
            assert grado != null;
            crearArchivo(archivo, fp, grado, lista_ciclos);
        }else{
            assert fp != null;
            assert grado != null;
            crearArchivo(archivo, fp, grado, lista_ciclos);
        }
    }

    public static void crearArchivo(File archivo, FamiliaProfesional fp, Grado grado, List<Ciclo> lista_ciclos) {
        try(BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(archivo, true))) {
            archivo.createNewFile();
            byte[] fp_text = fp.toString().getBytes(StandardCharsets.UTF_8);
            byte[] grado_text = grado.toString().getBytes(StandardCharsets.UTF_8);
            bos.write(fp_text);
            bos.write(grado_text);
            for(Ciclo ciclo1 : lista_ciclos){
                byte[] ciclo_text = ciclo1.toString().getBytes(StandardCharsets.UTF_8);
                bos.write(ciclo_text);
            }
        }catch (IOException e){
            System.err.println("Fichero no encontrado");
        }
    }

    public static String quitarComillas(String linea){
        if (linea.startsWith("'")) {
            linea = linea.substring(1, linea.length()-1);
        }
        return linea;
    }
}