package com.example.appprimerparcial.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appprimerparcial.model.Materia;
import com.example.appprimerparcial.databinding.ItemMateriaBinding;
import java.util.List;

public class MateriaAdapter extends RecyclerView.Adapter<MateriaAdapter.MateriaViewHolder> {
    private List<Materia> materias;
    private OnMateriaClickListener listener;

    public interface OnMateriaClickListener {
        void onMateriaClick(Materia materia);
    }

    public MateriaAdapter(List<Materia> materias, OnMateriaClickListener listener) {
        this.materias = materias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MateriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMateriaBinding binding = ItemMateriaBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MateriaViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MateriaViewHolder holder, int position) {
        Materia materia = materias.get(position);
        holder.binding.tvNombre.setText(materia.nombre);
        holder.binding.tvDescripcion.setText(materia.descripcion);
        holder.binding.getRoot().setOnClickListener(v -> {
            if (listener != null) listener.onMateriaClick(materia);
        });
    }

    @Override
    public int getItemCount() {
        return materias.size();
    }

    public static class MateriaViewHolder extends RecyclerView.ViewHolder {
        ItemMateriaBinding binding;
        public MateriaViewHolder(ItemMateriaBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
