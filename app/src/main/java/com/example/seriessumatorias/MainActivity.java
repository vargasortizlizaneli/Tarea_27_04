package com.example.seriessumatorias;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText txtNumero;
    Button btnGenerar;
    TextView txtResultado, txtSuma;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNumero = findViewById(R.id.txtNumero);
        btnGenerar = findViewById(R.id.btnGenerar);
        txtResultado = findViewById(R.id.txtResultado);
        txtSuma = findViewById(R.id.txtSuma);

        btnGenerar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generarSerie();
            }
        });
    }

    private void generarSerie() {
        String valor = txtNumero.getText().toString().trim();

        if (valor.isEmpty()) {
            txtNumero.setError("Debe ingresar un valor");
            txtNumero.requestFocus();
            txtResultado.setText("");
            txtSuma.setText("");
            return;
        }

        int n;

        try {
            n = Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            txtNumero.setError("Ingrese un número válido");
            txtNumero.requestFocus();
            txtResultado.setText("");
            txtSuma.setText("");
            return;
        }

        if (n <= 0) {
            txtNumero.setError("El valor de n debe ser mayor a 0");
            txtNumero.requestFocus();
            txtResultado.setText("");
            txtSuma.setText("");
            return;
        }

        StringBuilder serie = new StringBuilder();
        double suma = 0;

        for (int i = 1; i <= n; i++) {
            double termino = (i * i + 1) / 2.0;

            if (i % 2 == 0) {
                termino = termino * -1;
            }

            suma = suma + termino;

            serie.append(formatearNumero(termino));

            if (i < n) {
                serie.append(", ");
            }
        }

        txtResultado.setText(serie.toString());
        txtSuma.setText(formatearNumero(suma));
    }

    private String formatearNumero(double numero) {
        if (numero == (int) numero) {
            return String.valueOf((int) numero);
        } else {
            return String.valueOf(numero);
        }
    }
}