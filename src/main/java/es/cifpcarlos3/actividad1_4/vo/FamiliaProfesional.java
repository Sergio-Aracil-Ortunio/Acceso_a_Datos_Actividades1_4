package es.cifpcarlos3.actividad1_4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FamiliaProfesional {
    String cod;
    String nombre;

    @Override
    public String toString() {
        return "Familia Profesional: " + this.getNombre() + " (" + this.getCod() + ")\n";
    }
}
