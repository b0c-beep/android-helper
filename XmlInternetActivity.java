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

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class XmlInternetActivity extends AppCompatActivity {

    TextView tvDisplay;
    Button btnBack;

    private static final String xmlUrl = "https://pastebin.com/raw/sD7LVcLn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_xml_parser);

        tvDisplay = findViewById(R.id.tvDisplay);
        btnBack = findViewById(R.id.btnBack);

        processXml(tvDisplay);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(XmlInternetActivity.this, AppActivity.class);
                startActivity(intent);
            }
        });
    }

    private void processXml(TextView tv) {
        new Thread(() -> {
            try {
                String result = HttpManager.getUrlContent(xmlUrl);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        processResult(result, tv);
                    }
                });
            } catch (IOException e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tv.setText("Eroare rețea: " + e.getMessage());
                    }
                });
            }
        }).start();
    }

    private void processResult(String xmlString, TextView tv) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            InputSource is = new InputSource(new StringReader(xmlString));
            Document doc = dBuilder.parse(is);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("avion");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < nList.getLength(); i++) {
                Node node = nList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    int id = Integer.parseInt(element.getElementsByTagName("id").item(0).getTextContent());
                    String producator = element.getElementsByTagName("producator").item(0).getTextContent();
                    String model = element.getElementsByTagName("model").item(0).getTextContent();
                    String dataProd = element.getElementsByTagName("dataProductie").item(0).getTextContent();
                    float greutate = Float.parseFloat(element.getElementsByTagName("greutate").item(0).getTextContent());
                    String tip = element.getElementsByTagName("tip").item(0).getTextContent();

                    Avion avion = new Avion(
                            id,
                            producator,
                            model,
                            sdf.parse(dataProd),
                            greutate,
                            TipAvion.valueOf(tip)
                    );

                    AvioaneRepo.getInstance().addAvion(avion);
                    sb.append(avion.toString()).append("\n\n");
                }
            }

            tv.setText(sb.toString());

        } catch (Exception e) {
            tv.setText("Eroare la parsarea XML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}