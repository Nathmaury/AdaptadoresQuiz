package com.example.adaptadores;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadores.Clases.Auto;
import com.example.adaptadores.adaptadores.AutoAdaptador;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rcvPersonajes;
    List<Auto> listPersonajes = new ArrayList<>();


    private static final String BMW_IMG_1 =
            "https://images.pexels.com/photos/116675/pexels-photo-116675.jpeg?auto=compress&cs=tinysrgb&w=600";
    private static final String BMW_IMG_2 =
            "https://images.pexels.com/photos/2127738/pexels-photo-2127738.jpeg?auto=compress&cs=tinysrgb&w=600";
    private static final String TOYOTA_IMG_1 =
            "https://images.pexels.com/photos/162553/pexels-photo-162553.jpeg?auto=compress&cs=tinysrgb&w=600";
    private static final String TOYOTA_IMG_2 =
            "https://images.pexels.com/photos/112460/pexels-photo-112460.jpeg?auto=compress&cs=tinysrgb&w=600";
    private static final String FORD_IMG_1 =
            "https://images.pexels.com/photos/1592384/pexels-photo-1592384.jpeg?auto=compress&cs=tinysrgb&w=600";
    private static final String FORD_IMG_2 =
            "https://images.pexels.com/photos/2445548/pexels-photo-2445548.jpeg?auto=compress&cs=tinysrgb&w=600";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvPersonajes = findViewById(R.id.rcvPersonajes);

        Auto per1 = new Auto(BMW_IMG_1, BMW_IMG_2, "3 Series", "BMW", "Gris", "1540 kg");
        Auto per2 = new Auto(TOYOTA_IMG_1, TOYOTA_IMG_2, "Corolla", "Toyota", "Blanco", "1330 kg");
        Auto per3 = new Auto(FORD_IMG_1, FORD_IMG_2, "Mustang", "Ford", "Rojo", "1655 kg");

        listPersonajes.add(per1);
        listPersonajes.add(per2);
        listPersonajes.add(per3);

        rcvPersonajes.setLayoutManager(new LinearLayoutManager(this));
        rcvPersonajes.setAdapter(new AutoAdaptador(listPersonajes));
    }
}
