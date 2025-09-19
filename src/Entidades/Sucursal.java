package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter// Excluir empresa para evitar recursión infinita
@SuperBuilder

public class Sucursal {

    //Atributos

    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean es_Casa_Matriz;

    //Relaciones

    private Empresa empresa;
    private Domicilio domicilio;

    @Override
    public String toString() {
        return "Sucursal{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", horarioApertura=" + horarioApertura +
                ", horarioCierre=" + horarioCierre +
                ", esCasaMatriz=" + es_Casa_Matriz +
                ", domicilio=" + domicilio +  // Aquí se imprime el domicilio, que ya tiene su propia lógica de toString
                '}';
    }

}
