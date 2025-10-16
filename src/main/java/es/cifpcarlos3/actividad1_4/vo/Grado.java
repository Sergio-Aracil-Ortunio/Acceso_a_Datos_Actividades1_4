package es.cifpcarlos3.actividad1_4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grado {
    String cod;
    String nombre;
    String categoria;

    @Override
    public String toString() {
        return "Grado seleccionado: " + this.nombre + "\n";
    }
}
