package com.example.appprimerparcial.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Estudiante {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nombre;
    public String apellido;
    public String email;
}

