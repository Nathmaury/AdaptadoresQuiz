package com.example.adaptadores;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadores.Clases.Auto;
import com.example.adaptadores.Clases.CarrosApi;
import com.example.adaptadores.adaptadores.AutoAdaptador;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rcvPersonajes;
    List<Auto> listPersonajes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvPersonajes = findViewById(R.id.rcvPersonajes);

        // Mismo patrón que Rick and Morty: URL de imagen de API + datos del ítem
        Auto per1 = new Auto(
                CarrosApi.bmwImagen1(),
                CarrosApi.bmwImagen2(),
                "3 Series",
                "BMW",
                "Gris",
                "1540 kg");

        Auto per2 = new Auto(
                CarrosApi.toyotaImagen1(),
                CarrosApi.toyotaImagen2(),
                "Corolla",
                "Toyota",
                "Blanco",
                "1330 kg");

        Auto per3 = new Auto(
                CarrosApi.fordImagen1(),
                CarrosApi.fordImagen2(),
                "Mustang",
                "Ford",
                "Rojo",
                "1655 kg");

        listPersonajes.add(per1);
        listPersonajes.add(per2);
        listPersonajes.add(per3);

        rcvPersonajes.setLayoutManager(new LinearLayoutManager(this));
        rcvPersonajes.setAdapter(new AutoAdaptador(listPersonajes));
    }
}
