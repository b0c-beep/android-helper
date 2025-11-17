package com.example.BocMarioAdrian1085;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ProbaPracticaI_BocMarioAdrian1085 extends AppCompatActivity {

    Button butonAdauga;
    Button butonVizualizeaza;

    ArrayList<ClubFitness> lista;

    private static final int ADD_CODE = 100;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == ADD_CODE) {
            if(resultCode == AppCompatActivity.RESULT_OK)
                if(data != null) {
                    lista.add((ClubFitness) data.getSerializableExtra("OBIECT"));
                }
        }
    }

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

        Intent intent = getIntent();

        lista = new ArrayList<>();

        if(intent.hasExtra("LISTA")) {
            lista = (ArrayList<ClubFitness>) intent.getSerializableExtra("LISTA");
        }

        butonAdauga = findViewById(R.id.butonAdauga);
        butonVizualizeaza = findViewById(R.id.butonVizualizeaza);

        butonAdauga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ProbaPracticaI_BocMarioAdrian1085.this, AdaugaInregistrare.class);
                startActivityForResult(intent, ADD_CODE);

            }
        });

        butonVizualizeaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ProbaPracticaI_BocMarioAdrian1085.this, ListaInregistrari.class);
                intent.putExtra("LISTA", lista);
                startActivity(intent);

            }
        });


    }
}