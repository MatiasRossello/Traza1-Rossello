package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter// Excluir empresa para evitar recursión infinita
@SuperBuilder

public class Domicilio {

    //Atributos

    private Long id;
    private String calle;
    private Integer numero;
    private Integer cp;

    //Relaciones

    private Localidad localidad;


}
