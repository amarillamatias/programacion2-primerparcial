package com.example.appprimerparcial;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.appprimerparcial.adapter.EstudianteAdapter;
import com.example.appprimerparcial.model.Estudiante;
import com.example.appprimerparcial.databinding.ActivityVisualizarEstudiantesBinding;
import java.util.List;
import androidx.room.Room;

public class VisualizarEstudiantesActivity extends AppCompatActivity {
    private ActivityVisualizarEstudiantesBinding binding;
    private EstudianteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityVisualizarEstudiantesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AppDatabase db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "mi-db").allowMainThreadQueries().build();
        List<Estudiante> estudiantes = db.estudianteDao().listarTodos();

        adapter = new EstudianteAdapter(estudiantes, estudiante -> {
            // No se realiza ninguna acción al seleccionar en el visualizador
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }
}
