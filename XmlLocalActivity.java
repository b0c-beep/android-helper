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

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class XmlLocalActivity extends AppCompatActivity {

    TextView tvDisplay;
    Button btnBack;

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
                Intent intent = new Intent(XmlLocalActivity.this, AppActivity.class);
                startActivity(intent);
            }
        });
    }

    private void processXml(TextView tv) {

        try {
            InputStream is = getResources().openRawResource(R.raw.avioane_xml);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(is);
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("avion");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;


                    String id = element.getElementsByTagName("id").item(0).getTextContent();
                    String prod = element.getElementsByTagName("producator").item(0).getTextContent();
                    String model = element.getElementsByTagName("model").item(0).getTextContent();
                    String data = element.getElementsByTagName("dataProductie").item(0).getTextContent();
                    String greutate = element.getElementsByTagName("greutate").item(0).getTextContent();
                    String tip = element.getElementsByTagName("tip").item(0).getTextContent();

                    Avion avion = new Avion(
                            Integer.parseInt(id),
                            prod,
                            model,
                            sdf.parse(data),
                            Float.parseFloat(greutate),
                            TipAvion.valueOf(tip)
                    );

                    AvioaneRepo.getInstance().addAvion(avion);
                    sb.append(avion.toString()).append("\n\n");
                }
            }
            tv.setText(sb.toString());
            is.close();

        } catch (Exception e) {
            e.printStackTrace();
            tv.setText("Eroare XML: " + e.getMessage());
        }

    }
}