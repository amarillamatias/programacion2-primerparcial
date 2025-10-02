package com.example.appprimerparcial.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.appprimerparcial.model.Materia;
import java.util.List;

@Dao
public interface MateriaDao {
    @Insert
    void insertar(Materia materia);

    @Update
    void actualizar(Materia materia);

    @Delete
    void eliminar(Materia materia);

    @Query("SELECT * FROM Materia")
    List<Materia> listarTodos();

    @Query("SELECT * FROM Materia WHERE id = :id")
    Materia buscarPorId(int id);
}

