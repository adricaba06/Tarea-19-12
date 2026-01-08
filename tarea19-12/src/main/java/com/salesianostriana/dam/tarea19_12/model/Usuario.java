package com.salesianostriana.dam.tarea19_12.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
public class Usuario {

    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private int numTarjeta;
    private int pin;
    private double saldo;

    @OneToMany(mappedBy = "usuario")
    private List<Uso> usoList = new ArrayList<>();





}
