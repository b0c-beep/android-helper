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
import com.example.BocMarioAdrian1085.helpers.HttpManager;
import com.example.BocMarioAdrian1085.models.Avion;
import com.example.BocMarioAdrian1085.models.TipAvion;
import com.example.BocMarioAdrian1085.repos.AvioaneRepo;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class JsonInternetActivity extends AppCompatActivity {

    TextView tvDisplay;
    Button btnBack;

    private static final String jsonUrl = "https://pastebin.com/raw/S4qpvXsm";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_xml_parser);

        tvDisplay = findViewById(R.id.tvDisplay);
        btnBack = findViewById(R.id.btnBack);

        processJsonNetwork(tvDisplay);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JsonInternetActivity.this, AppActivity.class);
                startActivity(intent);
            }
        });
    }

    private void processJsonNetwork(TextView tv) {

        new Thread(() -> {
            try {

                String result = HttpManager.getUrlContent(jsonUrl);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        processResult(result, tv);
                    }
                });

            } catch (Exception e) {

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tv.setText("Eroare retea: " + e.getMessage());
                    }
                });

            }
        }).start();

    }

    private void processResult(String jsonString, TextView tv) {
        try {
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
            tv.setText("Eroare la parsarea JSON: " + e.getMessage());
        }
    }
}