package com.example.dam_test2_training4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Modifica extends AppCompatActivity {

    EditText editTextAbonament;
    Button butonModifica;

    Sala s;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_modifica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        s = null;
        if(getIntent().hasExtra("SALA")) {
            s = (Sala) getIntent().getSerializableExtra("SALA");
        }

        editTextAbonament = findViewById(R.id.editTextAbonament);
        butonModifica = findViewById(R.id.butonModifica);

        butonModifica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pretNouString = editTextAbonament.getText().toString();
                float pretNou;
                try {
                    pretNou = Float.parseFloat(pretNouString);
                    s.setCostAbonament(pretNou);
                    SalaDB.getInstance(Modifica.this).getSaliDAO().update(s);

                    Intent intent = new Intent(Modifica.this, MainActivity.class);
                    intent.putExtra("SALA", "RELOAD");
                    startActivity(intent);

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        });
    }
}