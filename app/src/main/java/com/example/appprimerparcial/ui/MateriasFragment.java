package com.example.appprimerparcial.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.appprimerparcial.databinding.FragmentMateriasBinding;

public class MateriasFragment extends Fragment {
    private FragmentMateriasBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMateriasBinding.inflate(inflater, container, false);
        // Aquí va la lógica de visualización o CRUD de materias
        return binding.getRoot();
    }
}

