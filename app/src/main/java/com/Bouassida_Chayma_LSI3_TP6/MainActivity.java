package com.Bouassida_Chayma_LSI3_TP6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nom, prix;
    Button b;
    Helper h = new Helper(MainActivity.this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        b = findViewById(R.id.add);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomStr = nom.getText().toString();
                String prixStr = prix.getText().toString();
                if (!nomStr.isEmpty() && !prixStr.isEmpty()) {
                    Produit p = new Produit(nomStr, Double.parseDouble(prixStr));
                    h.insertProduct(p);
                    Intent i = new Intent(MainActivity.this, listeProduit.class);
                    startActivity(i);
                }
            }
        });
    }
}
