package com.example.appprimerparcial;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appprimerparcial.databinding.InicioEstiloBinding;

public class Inicio extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InicioEstiloBinding binding = InicioEstiloBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Estudiantes
        binding.textView2.setOnClickListener(v -> {
            Intent intent = new Intent(this, CrudEstudiantesActivity.class);
            startActivity(intent);
        });
        // Materias
        binding.textView3.setOnClickListener(v -> {
            Intent intent = new Intent(this, CrudMateriasActivity.class);
            startActivity(intent);
        });
        // Inscripciones
        binding.textView4.setOnClickListener(v -> {
            Toast.makeText(this, "Inscripciones", Toast.LENGTH_SHORT).show();
            // Aquí puedes iniciar la Activity o Fragment de Inscripciones
        });
        // Calificaciones
        binding.textView5.setOnClickListener(v -> {
            Toast.makeText(this, "Calificaciones", Toast.LENGTH_SHORT).show();
            // Aquí puedes iniciar la Activity o Fragment de Calificaciones
        });
    }
}
