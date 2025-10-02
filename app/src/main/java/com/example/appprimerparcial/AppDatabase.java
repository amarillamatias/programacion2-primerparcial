package com.example.appprimerparcial;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.appprimerparcial.model.Estudiante;
import com.example.appprimerparcial.model.Materia;
import com.example.appprimerparcial.model.Inscripcion;
import com.example.appprimerparcial.model.Calificacion;
import com.example.appprimerparcial.dao.EstudianteDao;
import com.example.appprimerparcial.dao.MateriaDao;

@Database(entities = {Estudiante.class, Materia.class, Inscripcion.class, Calificacion.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract EstudianteDao estudianteDao();
    public abstract MateriaDao materiaDao();
}

