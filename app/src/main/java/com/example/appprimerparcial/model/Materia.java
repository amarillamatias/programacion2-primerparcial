package com.example.appprimerparcial.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Materia {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nombre;
    public String descripcion;
}

