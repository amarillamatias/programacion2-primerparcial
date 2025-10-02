package com.example.appprimerparcial;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appprimerparcial.databinding.ActivitySubmenuEstudiantesBinding;

public class SubmenuEstudiantesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySubmenuEstudiantesBinding binding = ActivitySubmenuEstudiantesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnCrud.setOnClickListener(v -> {
            Intent intent = new Intent(this, CrudEstudiantesActivity.class);
            startActivity(intent);
        });
        binding.btnVisualizar.setOnClickListener(v -> {
            Intent intent = new Intent(this, VisualizarEstudiantesActivity.class);
            startActivity(intent);
        });
    }
}
