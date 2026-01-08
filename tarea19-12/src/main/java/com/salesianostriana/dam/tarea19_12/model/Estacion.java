package com.salesianostriana.dam.tarea19_12.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Estacion {

    @Id
    @GeneratedValue
    private Long id;

    private int numero;
    private String nombre;
    private String coordenadas;
    private int capacidad;


    @OneToMany(mappedBy = "estacion")
    private List<Bicicleta> bicicletaList = new ArrayList<>();



}
