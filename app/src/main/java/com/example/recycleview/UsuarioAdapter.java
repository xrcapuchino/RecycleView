package com.example.recycleview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.ViewHolder> {
    private List<Usuario> listaUsuario;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView nombre_usuario;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nombre_usuario = itemView.findViewById(R.id.nombre_usuario);;
        }



    }
    public UsuarioAdapter(List<Usuario> listaUsuario) {
        this.listaUsuario = listaUsuario;
    }

    @NonNull
    @Override
    public UsuarioAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflamos la tarheta
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.intem_usuario, parent, false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioAdapter.ViewHolder holder, int position) {

        Usuario usuario = listaUsuario.get(position);
        holder.nombre_usuario.setText(usuario.getNombre());

        // Implementacion para hacer Toast al hacer click
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), "Nombre del usuario: " + usuario.getNombre(), Toast.LENGTH_SHORT).show();
            }

        });


    }

    @Override
    public int getItemCount() {
        if (listaUsuario == null){
            return 0;
        } else {
            return listaUsuario.size();
        }
    }
}
