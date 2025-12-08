package com.example.BocMarioAdrian1085.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.BocMarioAdrian1085.R;
import com.example.BocMarioAdrian1085.models.Avion;
import com.example.BocMarioAdrian1085.models.TipAvion;
import com.example.BocMarioAdrian1085.repos.AvioaneDB;
import com.example.BocMarioAdrian1085.repos.AvioaneRepo;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Date;

public class AddActivity extends AppCompatActivity {

    FloatingActionButton backButton;
    Button addButton;
    EditText inputId;
    EditText inputGreutate;
    EditText inputProducator;
    EditText inputModel;
    RadioGroup radioGroup;
    int selectedRadioButtonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddActivity.this, AppActivity.class);
                startActivity(intent);
            }
        });


        inputId = findViewById(R.id.inputId);
        inputGreutate = findViewById(R.id.inputGreutate);
        inputProducator = findViewById(R.id.inputProducator);
        inputModel = findViewById(R.id.inputModel);
        radioGroup = findViewById(R.id.radioGroup);


        addButton = findViewById(R.id.butonAdaugaAvion);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = inputId.getText().toString().trim().isEmpty() ? 0 :
                        Integer.parseInt(inputId.getText().toString().trim());
                int greutate = inputGreutate.getText().toString().trim().isEmpty() ? 0 :
                        Integer.parseInt(inputGreutate.getText().toString().trim());
                String producator = inputProducator.getText().toString().trim();
                String model = inputModel.getText().toString().trim();
                selectedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                TipAvion tip;

                if(selectedRadioButtonId == R.id.radioButtonReactie) { tip = TipAvion.AVION_CU_REACTIE; }
                else if(selectedRadioButtonId == R.id.radioButtonElice) { tip = TipAvion.AVION_CU_ELICE; }
                else if(selectedRadioButtonId == R.id.radioButtonTurbopropulsor) { tip = TipAvion.AVION_CU_TURBOPROPULSOR; }
                else { tip = TipAvion.AVION_CU_REACTIE; }

                if(id > 0 && greutate > 0 && !producator.isEmpty() && !model.isEmpty()) {
                    Toast.makeText(AddActivity.this, "Avion adaugat", Toast.LENGTH_SHORT).show();
//                    AvioaneRepo.getInstance().addAvion(new Avion(
//                            id,
//                            producator,
//                            model,
//                            new Date(),
//                            greutate,
//                            tip
//                    ));

                    Avion av = new Avion(
                            id,
                           producator,
                            model,
                            new Date(),
                            greutate,
                            tip);

                    AvioaneDB.getInstance(AddActivity.this).getAvioaneDao().insert(av);
                    Intent newIntent = new Intent(AddActivity.this, AppActivity.class);
                    startActivity(newIntent);
                }
                else {

                    AlertDialog.Builder builder = new AlertDialog.Builder(AddActivity.this);
                    builder.setTitle("Date invalide");
                    builder.setMessage("Reintroduceti datele!");
                    builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            inputId.setText("");
                            inputGreutate.setText("");
                            inputModel.setText("");
                            inputProducator.setText("");
                            radioGroup.check(R.id.radioButtonReactie);

                            dialog.dismiss();
                        }
                    });

                    AlertDialog dialog = builder.create();
                    dialog.show();

                }


            }
        });

    }
}