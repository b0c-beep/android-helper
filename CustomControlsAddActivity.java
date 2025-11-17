package com.example.BocMarioAdrian1085;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CustomControlsAddActivity extends AppCompatActivity {

    Spinner spinner;
    CheckBox checkbox;
    RadioGroup radiogroup;
    RadioButton selectedButton;
    FloatingActionButton floatbutton;
    Toolbar toolbar;
    ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_custom_controls_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinner = findViewById(R.id.spinner);
        checkbox = findViewById(R.id.checkbox);
        radiogroup = findViewById(R.id.radiogroup);
        floatbutton = findViewById(R.id.floatingbutton);

        image = findViewById(R.id.imageview);
        registerForContextMenu(image);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        List<String> vals = new ArrayList<>();
        Arrays.stream(EnumClass.values()).forEach(val -> vals.add(val.name()));
        ArrayAdapter<String> adapter = new ArrayAdapter<>(CustomControlsAddActivity.this, android.R.layout.simple_spinner_item, vals);
        spinner.setAdapter(adapter);

        floatbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                EnumClass enumVal = EnumClass.valueOf(spinner.getSelectedItem().toString());
                boolean check = checkbox.isChecked();
                selectedButton = findViewById(radiogroup.getCheckedRadioButtonId());
                String selectedVal = selectedButton.getText().toString().trim();

                Toast.makeText(CustomControlsAddActivity.this, enumVal.toString() + check + selectedVal, Toast.LENGTH_SHORT).show();

            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main_menu, menu);


        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.option1) {
            Toast.makeText(this, "pl1", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (item.getItemId() == R.id.option2) {
            Toast.makeText(this, "pl2", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (item.getItemId() == R.id.option3) {
            Toast.makeText(this, "pl3", Toast.LENGTH_SHORT).show();
            return true;
        }

        return false;
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.main_menu, menu);

        super.onCreateContextMenu(menu, v, menuInfo);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.option1) {
            Toast.makeText(this, "pl1", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (item.getItemId() == R.id.option2) {
            Toast.makeText(this, "pl2", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (item.getItemId() == R.id.option3) {
            Toast.makeText(this, "pl3", Toast.LENGTH_SHORT).show();
            return true;
        }

        return false;
    }
}