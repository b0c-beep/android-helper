package com.example.BocMarioAdrian1085;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AdaugaInregistrare extends AppCompatActivity {

    EditText inputNume;
    CheckBox checkboxAbonamentPremium;
    EditText inputDataDeschidere;
    EditText inputPret;
    EditText inputTotalAparate;
    Button butonAdaugareObiect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_inregistrare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputNume = findViewById(R.id.inputNume);
        checkboxAbonamentPremium = findViewById(R.id.checkboxAbonament);
        inputDataDeschidere = findViewById(R.id.inputDataDeschidere);
        inputPret = findViewById(R.id.inputPret);
        inputTotalAparate = findViewById(R.id.inputTotalAparate);
        butonAdaugareObiect = findViewById(R.id.butonAdaugareObiect);

        butonAdaugareObiect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nume = inputNume.getText().toString().trim();
                boolean areAbonamentPremium = checkboxAbonamentPremium.isChecked();
                String dataDeschidereStr = inputDataDeschidere.getText().toString().trim();
                String pretStr = inputPret.getText().toString().trim();
                String totalAparateStr = inputTotalAparate.getText().toString().trim();

                if(nume.isEmpty() || dataDeschidereStr.isEmpty() || pretStr.isEmpty() || totalAparateStr.isEmpty()) {
                    showErrorDialog();
                    return;
                }

                try {

                    SimpleDateFormat spd = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    Date dataDeschidere = spd.parse(dataDeschidereStr);
                    float pret = Float.parseFloat(pretStr);
                    int totalAparate = Integer.parseInt(totalAparateStr);

                    Intent intent = new Intent(AdaugaInregistrare.this, ProbaPracticaI_BocMarioAdrian1085.class);
                    intent.putExtra("OBIECT", new ClubFitness(nume, areAbonamentPremium, dataDeschidere, pret, totalAparate));
                    setResult(AppCompatActivity.RESULT_OK, intent);
                    finish();


                } catch (Exception e) {
                    e.printStackTrace();
                    showErrorDialog();
                }

            }
        });

    }

    private void showErrorDialog() {
        AlertDialog dialog = new AlertDialog.Builder(AdaugaInregistrare.this)
                .setTitle("Format invalid")
                .setMessage("Nu ati introdus bine datele")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .create();
        dialog.show();
    }

}