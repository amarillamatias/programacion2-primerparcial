package com.example.appprimerparcial.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

@Entity(foreignKeys = {
    @ForeignKey(entity = Estudiante.class, parentColumns = "id", childColumns = "estudianteId"),
    @ForeignKey(entity = Materia.class, parentColumns = "id", childColumns = "materiaId")
})
public class Inscripcion {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int estudianteId;
    public int materiaId;
    public String fecha;
}

