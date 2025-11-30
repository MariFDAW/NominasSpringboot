package org.nominas.nominasspringboot.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "empleados")
public class Empleado{

    @Id
    private String dni;
    private String nombre;
    private char sexo;
    private int categoria;
    private int anyos;
    private double sueldo;

}
