package com.example.calculadorabinariodecimallab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText txtBinario, txtDecimal;
    private Button btnConvertir, btnLimpiar;
    private int convertirNumeroBinarioADecimal(String numBinario){
        int numeroD = 0;
        int potencia = 0;
        for (int i = numBinario.length() - 1; i >= 0; i--) {
            if (numBinario.charAt(i) == '1') {
                numeroD += Math.pow(2, potencia);
            }
            potencia++;
        }
        return numeroD;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtBinario = findViewById(R.id.txtBinario);
        txtDecimal = findViewById(R.id.txtDecimal);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        txtDecimal.setEnabled(false);
        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String numeroSistemaBinario = txtBinario.getText().toString();
                if (!numeroSistemaBinario.isEmpty()) {
                    int numeroSistemaDecimal = convertirNumeroBinarioADecimal(numeroSistemaBinario);
                    txtDecimal.setText(String.valueOf(numeroSistemaDecimal));
                }
                else{
                    Toast.makeText(MainActivity.this, "Por favor, ingrese un número binario.", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtBinario.setText("");
                txtDecimal.setText("");
            }
        });
    }
}