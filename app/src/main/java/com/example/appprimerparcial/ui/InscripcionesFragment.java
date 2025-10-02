package com.example.appprimerparcial.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.appprimerparcial.databinding.FragmentInscripcionesBinding;

public class InscripcionesFragment extends Fragment {
    private FragmentInscripcionesBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentInscripcionesBinding.inflate(inflater, container, false);
        // Aquí va la lógica de visualización o CRUD de inscripciones
        return binding.getRoot();
    }
}

