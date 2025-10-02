package com.example.appprimerparcial.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

@Entity(foreignKeys = {
    @ForeignKey(entity = Inscripcion.class, parentColumns = "id", childColumns = "inscripcionId")
})
public class Calificacion {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int inscripcionId;
    public float nota;
}

