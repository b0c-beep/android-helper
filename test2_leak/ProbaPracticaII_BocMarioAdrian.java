package com.example.dam_test2_training_leaked;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Xml;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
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

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProbaPracticaII_BocMarioAdrian extends AppCompatActivity {

    Toolbar toolbar;
    TextView tvRezultat;
    ListView listview;

    List<Calculator> calculatoare;
    CalcAdapter adapter;

    private static final String jsonAddr = "https://pastebin.com/raw/S4qpvXsm";
    private static final String xmlAddr = "https://pastebin.com/raw/sD7LVcLn";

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

        calculatoare = new ArrayList<>();

        toolbar = findViewById(R.id.toolbar);
        tvRezultat = findViewById(R.id.tvRezultat);
        listview = findViewById(R.id.listview);

        adapter = new CalcAdapter(ProbaPracticaII_BocMarioAdrian.this, R.layout.list_item, calculatoare, this.getLayoutInflater());
        listview.setAdapter(adapter);
        //loadDB();

        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Calculator c = calculatoare.get(position);

                PopupMenu popupMenu = new PopupMenu(ProbaPracticaII_BocMarioAdrian.this, view);
                popupMenu.getMenuInflater().inflate(R.menu.popup, popupMenu.getMenu());

                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if(item.getItemId() == R.id.action_delete) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(ProbaPracticaII_BocMarioAdrian.this);
                            builder.setTitle("Atentie!!!!!!!");
                            builder.setMessage("Esti sigur ca vrei sa stergi acest element din baza de date?");
                            builder.setNegativeButton("NU", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            }).setPositiveButton("DA", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    CalculatoareDB.getInstance(ProbaPracticaII_BocMarioAdrian.this).getCalculatoareDAO().delete(c);
                                    loadDB();
                                }
                            });

                            AlertDialog dialog = builder.create();
                            dialog.show();

                            return true;
                        }

                        return false;
                    }
                });

                popupMenu.show();

            }
        });

        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        this.getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.action_incarca_fisier) {
            //getJson();
            getXml();
            return true;
        } else if (item.getItemId() == R.id.action_salveaza_date) {
            salveazaInDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date) {
            incarcaDate();
            return true;
        } else if (item.getItemId() == R.id.action_despre) {
            Intent intent = new Intent(ProbaPracticaII_BocMarioAdrian.this, Despre.class);
            startActivity(intent);
            return true;
        }

        return false;
    }

    private void getJson() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String content = HttpManager.getUrlContent(jsonAddr);

                Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                Type listType = new TypeToken<List<Calculator>>(){}.getType();

                List<Calculator> calc = gson.fromJson(content, listType);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        calc.forEach(c -> {
                            calculatoare.add(c);
                        });
                        Toast.makeText(ProbaPracticaII_BocMarioAdrian.this, calc.size() + " elemente adaugate", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }

    private void getXml() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String content = HttpManager.getUrlContent(xmlAddr);

                XmlPullParser parser = null;
                int eventType;
                String tag = "";
                String tagText = "";
                Calculator calcCurrent = null;
                List<Calculator> calcNoi = new ArrayList<>();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

                try {
                    parser = Xml.newPullParser();
                    parser.setInput(new StringReader(content));
                    eventType = parser.getEventType();

                    while (eventType != XmlPullParser.END_DOCUMENT) {
                        tag = parser.getName();
                        switch (eventType) {
                            case XmlPullParser.START_TAG:
                                if("calculator".equalsIgnoreCase(tag)) {
                                    calcCurrent = new Calculator();
                                }
                                break;
                            case XmlPullParser.TEXT:
                                tagText = parser.getText();
                                break;
                            case XmlPullParser.END_TAG:
                                if (calcCurrent != null) {
                                    if("calculator".equalsIgnoreCase(tag)) {
                                        calcNoi.add(calcCurrent);
                                    } else if ("producator".equalsIgnoreCase(tag)) {
                                        calcCurrent.setProducator(tagText);
                                    } else if ("model".equalsIgnoreCase(tag)) {
                                        calcCurrent.setModel(tagText);
                                    } else if ("placaIntegrata".equalsIgnoreCase(tag)) {
                                        calcCurrent.setPlacaIntegrata(Boolean.valueOf(tagText));
                                    } else if ("frecventaProcesor".equalsIgnoreCase(tag)) {
                                        calcCurrent.setFrecventaProcesor(Float.valueOf(tagText));
                                    } else if ("dataCumparare".equalsIgnoreCase(tag)) {
                                        calcCurrent.setDataCumparare(sdf.parse(tagText));
                                    }
                                }
                                break;
                        }
                        eventType = parser.next();
                    }


                } catch (XmlPullParserException | IOException | ParseException e) {
                    throw new RuntimeException(e);
                }

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        calculatoare.addAll(calcNoi);
                        Toast.makeText(ProbaPracticaII_BocMarioAdrian.this, calcNoi.size() + " elemente xml", Toast.LENGTH_SHORT).show();
                    }
                });

            }
        }).start();
    }

    private void salveazaInDB() {
        CalculatoareDB.getInstance(ProbaPracticaII_BocMarioAdrian.this).getCalculatoareDAO().insert(calculatoare);
        Toast.makeText(this, calculatoare.size() + " elemente salvate in baza de date", Toast.LENGTH_SHORT).show();
    }

    private void incarcaDate() {
        calculatoare.clear();
        List<Calculator> cnoi = CalculatoareDB.getInstance(ProbaPracticaII_BocMarioAdrian.this).getCalculatoareDAO().getAllOrdered();
        StringBuilder sb = new StringBuilder();
        calculatoare.addAll(cnoi);
        calculatoare.forEach(c -> {
            sb.append(c.toString());
            sb.append("\n");
        });
        tvRezultat.setText(sb.toString());
        adapter.notifyDataSetChanged();
    }

    private void loadDB() {
        calculatoare.clear();
        List<Calculator> cnoi = CalculatoareDB.getInstance(ProbaPracticaII_BocMarioAdrian.this).getCalculatoareDAO().getAll();
        calculatoare.addAll(cnoi);
        adapter.notifyDataSetChanged();
    }
}