package com.example.actividadsemana6;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class inicio extends AppCompatActivity {

    EditText etNombreFoto;
    Button btAceptar;
    Button btnDescargar;
    Bitmap imagenDescargada; // guardará la imagen descargada

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNombreFoto = findViewById(R.id.ETNombreFoto);
        btAceptar = findViewById(R.id.BTAceptar);
        btnDescargar = findViewById(R.id.BTDescargar);

        // Desactivamos Aceptar hasta que la imagen esté lista
        btAceptar.setEnabled(false);

        // Acción del botón Descargar (usa Thread para descargar en segundo plano)
        btnDescargar.setOnClickListener(v -> {
            btAceptar.setEnabled(false); // bloquear Aceptar mientras descarga
            Toast.makeText(this, "Descargando imagen...", Toast.LENGTH_SHORT).show();

            new Thread(() -> {
                try {
                    String urlStr = "https://preview.redd.it/3wlrfietzzq31.jpg?width=640&crop=smart&auto=webp&s=fac76e26c430a104b182b73389c5ca0d951d46d8";
                    URL url = new URL(urlStr);
                    HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
                    conexion.connect();

                    if (conexion.getResponseCode() != HttpURLConnection.HTTP_OK) {
                        throw new Exception("Error en la conexión: " + conexion.getResponseCode());
                    }

                    InputStream inputStream = conexion.getInputStream();
                    imagenDescargada = BitmapFactory.decodeStream(inputStream);
                    conexion.disconnect();

                    // Volvemos al hilo principal para habilitar Aceptar y mostrar mensaje
                    runOnUiThread(() -> {
                        Toast.makeText(inicio.this, "Imagen descargada correctamente", Toast.LENGTH_SHORT).show();
                        btAceptar.setEnabled(true);
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(() ->
                            Toast.makeText(inicio.this, "Error al descargar la imagen", Toast.LENGTH_SHORT).show()
                    );
                }
            }).start();
        });

        // Acción del botón Aceptar (envía nombre + imagen al MainActivity)
        btAceptar.setOnClickListener(view -> {
            String nombre = etNombreFoto.getText().toString();

            // Aquí ya no hace falta verificar null porque el botón solo se habilita si imagenDescargada != null

            // Convertimos la imagen en bytes
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imagenDescargada.compress(Bitmap.CompressFormat.PNG, 100, stream);
            byte[] bytes = stream.toByteArray();

            // Enviamos al otro Activity
            Intent intent = new Intent(inicio.this, MainActivity.class);
            intent.putExtra("nombreFoto", nombre);
            intent.putExtra("imagen", bytes);
            startActivity(intent);
        });
    }
}
