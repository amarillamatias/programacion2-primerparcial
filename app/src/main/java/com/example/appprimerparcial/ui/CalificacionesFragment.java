package com.example.appprimerparcial.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.appprimerparcial.databinding.FragmentCalificacionesBinding;

public class CalificacionesFragment extends Fragment {
    private FragmentCalificacionesBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCalificacionesBinding.inflate(inflater, container, false);
        // Aquí va la lógica de visualización o CRUD de calificaciones
        return binding.getRoot();
    }
}

