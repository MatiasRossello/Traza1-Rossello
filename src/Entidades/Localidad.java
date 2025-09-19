package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter// Excluir empresa para evitar recursión infinita
@SuperBuilder

public class Localidad {

    //Atributos

    private Long id;
    private String nombre;

    //Relaciones

    private Set<Domicilio> domicilios = new HashSet<>();
    private Provincia provincia;

    @Override
    public String toString() {
        return "Localidad{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", provincia=" + (provincia != null ? provincia.getNombre() : null) + // Evitar recursión infinita
                '}';
    }



}
