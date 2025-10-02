package com.example.appprimerparcial.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appprimerparcial.model.Estudiante;
import com.example.appprimerparcial.databinding.ItemEstudianteBinding;
import java.util.List;

public class EstudianteAdapter extends RecyclerView.Adapter<EstudianteAdapter.EstudianteViewHolder> {
    private List<Estudiante> estudiantes;
    private OnEstudianteClickListener listener;

    public interface OnEstudianteClickListener {
        void onEstudianteClick(Estudiante estudiante);
    }

    public EstudianteAdapter(List<Estudiante> estudiantes, OnEstudianteClickListener listener) {
        this.estudiantes = estudiantes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EstudianteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEstudianteBinding binding = ItemEstudianteBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EstudianteViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EstudianteViewHolder holder, int position) {
        Estudiante estudiante = estudiantes.get(position);
        holder.binding.tvNombre.setText(estudiante.nombre);
        holder.binding.tvApellido.setText(estudiante.apellido);
        holder.binding.tvEmail.setText(estudiante.email);
        holder.binding.getRoot().setOnClickListener(v -> {
            if (listener != null) listener.onEstudianteClick(estudiante);
        });
    }

    @Override
    public int getItemCount() {
        return estudiantes.size();
    }

    public static class EstudianteViewHolder extends RecyclerView.ViewHolder {
        ItemEstudianteBinding binding;
        public EstudianteViewHolder(ItemEstudianteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
