package es.cifpcarlos3.actividad1_4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ciclo implements Serializable {
    String cod;
    String nombre;
    String horas;
    FamiliaProfesional familia;
    Grado grado;

    @Override
    public String toString() {
        return "El ciclo " + this.getNombre() + " incluido en la familia de " + familia.getNombre() + " es un ciclo formativo de " + grado.getNombre() + ".\n";
    }
}
