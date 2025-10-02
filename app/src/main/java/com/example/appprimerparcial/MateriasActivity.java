package com.example.appprimerparcial;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.appprimerparcial.adapter.MateriaAdapter;
import com.example.appprimerparcial.model.Materia;
import com.example.appprimerparcial.databinding.ActivityMateriasBinding;
import java.util.List;
import androidx.room.Room;

public class MateriasActivity extends AppCompatActivity {
    private ActivityMateriasBinding binding;
    private MateriaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMateriasBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AppDatabase db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "mi-db").allowMainThreadQueries().build();
        List<Materia> materias = db.materiaDao().listarTodos();

        adapter = new MateriaAdapter(materias, materia -> {
            // Puedes agregar aquí la lógica para seleccionar una materia, mostrar detalles, etc.
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }
}
