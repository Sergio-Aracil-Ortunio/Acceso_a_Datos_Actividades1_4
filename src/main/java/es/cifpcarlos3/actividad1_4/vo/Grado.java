package es.cifpcarlos3.actividad1_4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grado implements Serializable {
    String cod;
    String nombre;
    String categoria;

    @Override
    public String toString() {
        return "Grado seleccionado: " + this.nombre + "\n";
    }
}
