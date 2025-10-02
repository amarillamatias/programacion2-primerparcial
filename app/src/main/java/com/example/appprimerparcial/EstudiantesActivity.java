package com.example.appprimerparcial;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.appprimerparcial.adapter.EstudianteAdapter;
import com.example.appprimerparcial.model.Estudiante;
import com.example.appprimerparcial.databinding.ActivityEstudiantesBinding;
import java.util.List;
import androidx.room.Room;

public class EstudiantesActivity extends AppCompatActivity {
    private ActivityEstudiantesBinding binding;
    private EstudianteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEstudiantesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AppDatabase db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "mi-db").allowMainThreadQueries().build();
        List<Estudiante> estudiantes = db.estudianteDao().listarTodos();

        adapter = new EstudianteAdapter(estudiantes, estudiante -> {
            // Puedes agregar aquí la lógica para seleccionar un estudiante, mostrar detalles, etc.
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }
}
