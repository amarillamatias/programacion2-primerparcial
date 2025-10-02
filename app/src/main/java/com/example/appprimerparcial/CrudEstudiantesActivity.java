package com.example.appprimerparcial;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.appprimerparcial.adapter.EstudianteAdapter;
import com.example.appprimerparcial.model.Estudiante;
import com.example.appprimerparcial.databinding.ActivityCrudEstudiantesBinding;
import java.util.List;
import androidx.room.Room;

public class CrudEstudiantesActivity extends AppCompatActivity {
    private ActivityCrudEstudiantesBinding binding;
    private EstudianteAdapter adapter;
    private AppDatabase db;
    private List<Estudiante> estudiantes;
    private Estudiante estudianteSeleccionado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCrudEstudiantesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "mi-db").allowMainThreadQueries().build();
        estudiantes = db.estudianteDao().listarTodos();

        adapter = new EstudianteAdapter(estudiantes, estudiante -> {
            estudianteSeleccionado = estudiante;
            binding.etNombre.setText(estudiante.nombre);
            binding.etApellido.setText(estudiante.apellido);
            binding.etEmail.setText(estudiante.email);
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        binding.btnAgregar.setOnClickListener(v -> {
            String nombre = binding.etNombre.getText().toString();
            String apellido = binding.etApellido.getText().toString();
            String email = binding.etEmail.getText().toString();
            if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            Estudiante nuevo = new Estudiante();
            nuevo.nombre = nombre;
            nuevo.apellido = apellido;
            nuevo.email = email;
            db.estudianteDao().insertar(nuevo);
            actualizarListado();
            limpiarCampos();
        });

        binding.btnEditar.setOnClickListener(v -> {
            if (estudianteSeleccionado == null) {
                Toast.makeText(this, "Seleccione un estudiante", Toast.LENGTH_SHORT).show();
                return;
            }
            estudianteSeleccionado.nombre = binding.etNombre.getText().toString();
            estudianteSeleccionado.apellido = binding.etApellido.getText().toString();
            estudianteSeleccionado.email = binding.etEmail.getText().toString();
            db.estudianteDao().actualizar(estudianteSeleccionado);
            actualizarListado();
            limpiarCampos();
        });

        binding.btnEliminar.setOnClickListener(v -> {
            if (estudianteSeleccionado == null) {
                Toast.makeText(this, "Seleccione un estudiante", Toast.LENGTH_SHORT).show();
                return;
            }
            db.estudianteDao().eliminar(estudianteSeleccionado);
            actualizarListado();
            limpiarCampos();
        });
    }

    private void actualizarListado() {
        estudiantes.clear();
        estudiantes.addAll(db.estudianteDao().listarTodos());
        adapter.notifyDataSetChanged();
    }

    private void limpiarCampos() {
        binding.etNombre.setText("");
        binding.etApellido.setText("");
        binding.etEmail.setText("");
        estudianteSeleccionado = null;
    }
}
