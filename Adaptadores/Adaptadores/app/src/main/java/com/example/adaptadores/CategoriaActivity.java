package com.example.adaptadores;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CategoriaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categoria);

        Button btnCarros = findViewById(R.id.btnCarros);
        btnCarros.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
    }
}
