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
public class Bicicleta {

    @Id
    @GeneratedValue
    private Long id;
    private String marca;
    private String modelo;
    private Estado estado;

    @ManyToOne
    @JoinColumn(name="estacion_id")
    private Estacion estacion;

    @OneToMany(mappedBy = "bicicleta")
    private List<Uso> usoList = new ArrayList<>();




}
