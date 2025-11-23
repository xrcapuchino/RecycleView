package com.example.recycleview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    UsuarioAdapter adapter;
    ArrayList<Usuario> lista;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);

        lista = new ArrayList<>();
        lista.add(new Usuario("Elio"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Elio"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Elio"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));
        lista.add(new Usuario("Maria"));
        lista.add(new Usuario("Jose"));
        lista.add(new Usuario("Pedro"));
        lista.add(new Usuario("Juan"));


        adapter = new UsuarioAdapter(lista);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

    }
}