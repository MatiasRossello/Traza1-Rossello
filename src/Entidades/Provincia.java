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

public class Provincia {

    //Atributos

    private Long id;
    private String nombre;

    //Relaciones

    private Set<Localidad> localidades = new HashSet<>();
    private Pais pais;


}
