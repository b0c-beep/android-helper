package com.example.dam_test2_training;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    ListView listview;

    ArrayList<Masina> masini;
    MasinaAdapter adapter;

    private static final String jsonPastebinAddress = "https://pastebin.com/raw/S4qpvXsm";
    private static final String xmlPastebinAddress = "https://pastebin.com/raw/sD7LVcLn";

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

        masini = new ArrayList<>();


        toolbar = findViewById(R.id.toolbar);
        listview = findViewById(R.id.listview);

        setSupportActionBar(toolbar);

        adapter = new MasinaAdapter(this, R.layout.list_item, masini, this.getLayoutInflater());
        listview.setAdapter(adapter);

        loadMasiniFromDb();

    }

    private void loadMasiniFromDb() {
        masini.clear();
        List<Masina> masinidb = MasiniDB.getInstance(MainActivity.this).getMasinaDAO().getAll();
        masini.addAll(masinidb);
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        this.getMenuInflater().inflate(R.menu.appbar, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.action_json_link) {
            getJson();
            return true;
        }
        else if (item.getItemId() == R.id.action_xml_link) {
            getXml();
            return true;
        }

        return false;
    }

    private void getJson() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String content = null;
                try {
                    content = HttpManager.getUrlContent(jsonPastebinAddress);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                Type listType = new TypeToken<ArrayList<Masina>>(){}.getType();

                ArrayList<Masina> masiniNoi = gson.fromJson(content, listType);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        masiniNoi.forEach(m -> {
                            //masini.add(m);
                            MasiniDB.getInstance(MainActivity.this).getMasinaDAO().insert(m);
                            loadMasiniFromDb();
                            Toast.makeText(MainActivity.this, m.toString(), Toast.LENGTH_SHORT).show();
                        });

                        adapter.notifyDataSetChanged();
                    }
                });

            }
        }).start();
    }

    private void getXml(){
        new Thread(new Runnable() {
            @Override
            public void run() {

                String content = null;
                try {
                    content = HttpManager.getUrlContent(xmlPastebinAddress);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                ArrayList<Masina> masiniNoi = new ArrayList<>();
                String tag = "";
                String tagText = "";
                XmlPullParserFactory factory = null;
                XmlPullParser parser = null;
                Masina masinaCurenta = null;
                int eventType;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                try {
                     factory = XmlPullParserFactory.newInstance();
                     parser = factory.newPullParser();
                     parser.setInput(new StringReader(content));
                     eventType = parser.getEventType();
                } catch (XmlPullParserException e) {
                    throw new RuntimeException(e);
                }

                while(eventType != XmlPullParser.END_DOCUMENT) {
                    tag = parser.getName();
                    switch(eventType) {
                        case XmlPullParser.START_TAG:
                            if("masina".equalsIgnoreCase(tag)) {
                                masinaCurenta = new Masina();
                            }
                            break;
                        case XmlPullParser.TEXT:
                            tagText = parser.getText();
                            break;
                        case XmlPullParser.END_TAG:
                            if (masinaCurenta != null) {
                                if ("masina".equalsIgnoreCase(tag)) {
                                    masiniNoi.add(masinaCurenta);
                                }else if("id".equalsIgnoreCase(tag)){
                                    masinaCurenta.setId(Integer.parseInt(tagText));
                                } else if ("producator".equalsIgnoreCase(tag)) {
                                    masinaCurenta.setProducator(tagText);
                                } else if ("model".equalsIgnoreCase(tag)) {
                                    masinaCurenta.setModel(tagText);
                                } else if("dataLansare".equalsIgnoreCase(tag)) {
                                    try {
                                        masinaCurenta.setDataLansare(sdf.parse(tagText));
                                    } catch (ParseException e) {
                                        throw new RuntimeException(e);
                                    }
                                }   else if ("pret".equalsIgnoreCase(tag)) {
                                    masinaCurenta.setPret(Float.parseFloat(tagText));
                                } else if ("esteElectrica".equalsIgnoreCase(tag)) {
                                    masinaCurenta.setEsteElectrica(Boolean.parseBoolean(tagText));
                                }
                            }
                            break;
                    }
                    try {
                        eventType = parser.next();
                    } catch (IOException | XmlPullParserException e) {
                        throw new RuntimeException(e);
                    }
                }
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        masiniNoi.forEach(m -> {
                            //masini.add(m);
                            MasiniDB.getInstance(MainActivity.this).getMasinaDAO().insert(m);
                            loadMasiniFromDb();
                            Toast.makeText(MainActivity.this, m.toString(), Toast.LENGTH_SHORT).show();
                        });
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }
}