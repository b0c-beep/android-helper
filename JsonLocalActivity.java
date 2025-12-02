package com.example.BocMarioAdrian1085.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.BocMarioAdrian1085.R;
import com.example.BocMarioAdrian1085.models.Avion;
import com.example.BocMarioAdrian1085.models.TipAvion;
import com.example.BocMarioAdrian1085.repos.AvioaneRepo;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class JsonLocalActivity extends AppCompatActivity {

    TextView tvDisplay;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_xml_parser);

        tvDisplay = findViewById(R.id.tvDisplay);
        btnBack = findViewById(R.id.btnBack);

        processJsonLocal(tvDisplay);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JsonLocalActivity.this, AppActivity.class);
                startActivity(intent);
            }
        });
    }

    private void processJsonLocal(TextView tv) {
        try {

            InputStream is = getResources().openRawResource(R.raw.avioane_json);
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            String jsonString = new String(buffer);


            JSONArray jsonArray = new JSONArray(jsonString);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                Avion avion = new Avion(
                        obj.getInt("id"),
                        obj.getString("producator"),
                        obj.getString("model"),
                        sdf.parse(obj.getString("dataProductie")),
                        (float) obj.getDouble("greutate"),
                        TipAvion.valueOf(obj.getString("tip"))
                );

                AvioaneRepo.getInstance().addAvion(avion);
                sb.append(avion.toString()).append("\n\n");
            }

            tv.setText(sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
            tv.setText("Error: " + e.getMessage());
        }
    }
}