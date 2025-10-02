package com.example.appprimerparcial.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.appprimerparcial.model.Estudiante;
import java.util.List;

@Dao
public interface EstudianteDao {
    @Insert
    void insertar(Estudiante estudiante);

    @Update
    void actualizar(Estudiante estudiante);

    @Delete
    void eliminar(Estudiante estudiante);

    @Query("SELECT * FROM Estudiante")
    List<Estudiante> listarTodos();

    @Query("SELECT * FROM Estudiante WHERE id = :id")
    Estudiante buscarPorId(int id);
}

