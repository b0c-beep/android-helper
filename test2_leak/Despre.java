package com.example.dam_test2_training_leaked;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Despre extends AppCompatActivity {

    TextView tv;
    List<Calculator> cs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_despre);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cs = new ArrayList<>();

        tv = findViewById(R.id.tvDb);

        cs.clear();
        cs = CalculatoareDB.getInstance(Despre.this).getCalculatoareDAO().getAllGoodProcessors(3.5f);
        StringBuilder sb = new StringBuilder();
        cs.forEach(c -> {
            sb.append(c.toString());
            sb.append("\n\n");
        });

        tv.setText(sb.toString());
    }
}