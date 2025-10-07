package com.example.actividadsemana6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias a los elementos de la vista
        TextView TVResultado = findViewById(R.id.TVResultado);
        ImageView imageViewResultado = findViewById(R.id.imageViewResultado); // lo agregaremos en XML

        // Recuperamos los datos enviados desde 'inicio.java'
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombreFoto = extras.getString("nombreFoto");
            TVResultado.setText("Nombre de la foto: " + nombreFoto);

            // Si también viene la imagen, la mostramos
            byte[] bytes = extras.getByteArray("imagen");
            if (bytes != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                imageViewResultado.setImageBitmap(bitmap);
            }
        }
    }
}
