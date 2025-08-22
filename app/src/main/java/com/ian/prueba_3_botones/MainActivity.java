package com.ian.prueba_3_botones;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_azul, btn_rojo, btn_verde;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        btn_azul = findViewById(R.id.btn_azul);
        btn_rojo = findViewById(R.id.btn_rojo);
        btn_verde = findViewById(R.id.btn_verde);

        btn_azul.setOnClickListener( v -> Toast.makeText(this, "Boton Azul / Saludos", Toast.LENGTH_SHORT).show());
        btn_rojo.setOnClickListener( v -> Toast.makeText(this, "Boton Rojo / ¿Todo bien?", Toast.LENGTH_SHORT).show());
        btn_verde.setOnClickListener( v -> Toast.makeText(this, "Boton Verde / ¡Adios!", Toast.LENGTH_SHORT).show());
    }
}