package com.example.appprimerparcial;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.appprimerparcial.adapter.MateriaAdapter;
import com.example.appprimerparcial.model.Materia;
import com.example.appprimerparcial.databinding.ActivityCrudMateriasBinding;
import java.util.List;
import androidx.room.Room;
import android.view.View;
import android.widget.Toast;

public class CrudMateriasActivity extends AppCompatActivity {
    private ActivityCrudMateriasBinding binding;
    private MateriaAdapter adapter;
    private AppDatabase db;
    private List<Materia> materias;
    private Materia materiaSeleccionada = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCrudMateriasBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "mi-db").allowMainThreadQueries().build();
        materias = db.materiaDao().listarTodos();

        adapter = new MateriaAdapter(materias, materia -> {
            materiaSeleccionada = materia;
            binding.etNombreMateria.setText(materia.nombre);
            binding.etDescripcionMateria.setText(materia.descripcion);
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        binding.btnAgregar.setOnClickListener(v -> {
            String nombre = binding.etNombreMateria.getText().toString();
            String descripcion = binding.etDescripcionMateria.getText().toString();
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show();
                return;
            }
            Materia nueva = new Materia();
            nueva.nombre = nombre;
            nueva.descripcion = descripcion;
            db.materiaDao().insertar(nueva);
            actualizarListado();
            limpiarCampos();
        });

        binding.btnEditar.setOnClickListener(v -> {
            if (materiaSeleccionada == null) {
                Toast.makeText(this, "Seleccione una materia", Toast.LENGTH_SHORT).show();
                return;
            }
            materiaSeleccionada.nombre = binding.etNombreMateria.getText().toString();
            materiaSeleccionada.descripcion = binding.etDescripcionMateria.getText().toString();
            db.materiaDao().actualizar(materiaSeleccionada);
            actualizarListado();
            limpiarCampos();
        });

        binding.btnEliminar.setOnClickListener(v -> {
            if (materiaSeleccionada == null) {
                Toast.makeText(this, "Seleccione una materia", Toast.LENGTH_SHORT).show();
                return;
            }
            db.materiaDao().eliminar(materiaSeleccionada);
            actualizarListado();
            limpiarCampos();
        });
    }

    private void actualizarListado() {
        materias.clear();
        materias.addAll(db.materiaDao().listarTodos());
        adapter.notifyDataSetChanged();
    }

    private void limpiarCampos() {
        binding.etNombreMateria.setText("");
        binding.etDescripcionMateria.setText("");
        materiaSeleccionada = null;
    }
}
