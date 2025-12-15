package com.example.dam_test2_training4;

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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    TextView textview;
    ListView listview;

    List<Sala> sali;
    SalaAdapter adapter;

    private static final String jsonAddr = "https://pastebin.com/raw/6HZwacQk";
    private static final String xmlAddr = "https://pastebin.com/raw/GWgqnyjt";
    private static final String csvAddr = "https://pastebin.com/raw/8w00u9CP";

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

        sali = new ArrayList<>();

        toolbar = findViewById(R.id.toolbar);
        textview = findViewById(R.id.textview);
        listview = findViewById(R.id.listview);


        adapter = new SalaAdapter(MainActivity.this, R.layout.list_item, sali, this.getLayoutInflater());
        listview.setAdapter(adapter);

        if (getIntent().hasExtra("SALA")) {
            incarcaDateDB();
        }

        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Sala s = sali.get(position);

                PopupMenu popupMenu = new PopupMenu(MainActivity.this, view);
                popupMenu.getMenuInflater().inflate(R.menu.popup, popupMenu.getMenu());

                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if(item.getItemId() == R.id.action_sterge) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle("Atentie!!");
                            builder.setMessage("Esti sigur ca vrei sa stergi acest element?");
                            builder.setNegativeButton("NU", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            });
                            builder.setPositiveButton("DA", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    SalaDB.getInstance(MainActivity.this).getSaliDAO().delete(s);
                                    incarcaDateDB();
                                }
                            });

                            AlertDialog dialog = builder.create();
                            dialog.show();

                            return true;
                        } else if (item.getItemId() == R.id.action_modifica) {
                            Intent intent = new Intent(MainActivity.this, Modifica.class);
                            intent.putExtra("SALA", s);
                            startActivity(intent);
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
        if(item.getItemId() == R.id.action_incarca_json) {
            getJson();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_xml) {
            getXml();
            return true;
        } else if (item.getItemId() == R.id.action_salveaza_date) {
            salveazaInDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date) {
            incarcaDateDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date_ordonate) {
            incarcaDateOrdonate();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date_dupa_cerinta) {
            incarcaDateDupaCerinta();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_csv) {
            getCSV();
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
                Type listType = new TypeToken<List<Sala>>(){}.getType();

                List<Sala> saliNoi = gson.fromJson(content, listType);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        saliNoi.forEach(s -> {
                            sali.add(s);
                            Toast.makeText(MainActivity.this, s.toString(), Toast.LENGTH_SHORT).show();
                        });
                    }
                });

            }
        }).start();
    }

    private void salveazaInDB() {
        SalaDB.getInstance(MainActivity.this).getSaliDAO().insert(sali);
        Toast.makeText(this, sali.size() + " elemente salvate in DB", Toast.LENGTH_SHORT).show();
    }

    private void incarcaDateDB() {
        sali.clear();
        List<Sala> s = SalaDB.getInstance(MainActivity.this).getSaliDAO().getAll();
        sali.addAll(s);

        StringBuilder sb = new StringBuilder();
        sali.forEach(sa -> {
            sb.append(sa.toString()).append("\n\n");
        });
        textview.setText(sb.toString());

        adapter.notifyDataSetChanged();
    }

    private void incarcaDateOrdonate() {
        sali.clear();
        List<Sala> s = SalaDB.getInstance(MainActivity.this).getSaliDAO().getAllOrdered();
        sali.addAll(s);

        StringBuilder sb = new StringBuilder();
        sali.forEach(sa -> {
            sb.append(sa.toString()).append("\n\n");
        });
        textview.setText(sb.toString());

        adapter.notifyDataSetChanged();
    }

    private void incarcaDateDupaCerinta() {
        sali.clear();
        List<Sala> s = SalaDB.getInstance(MainActivity.this).getSaliDAO().getAllCerinta();
        sali.addAll(s);

        StringBuilder sb = new StringBuilder();
        sali.forEach(sa -> {
            sb.append(sa.toString()).append("\n\n");
        });
        textview.setText(sb.toString());

        adapter.notifyDataSetChanged();
    }

    private void getXml() {
        new Thread(new Runnable() {
            @Override
            public void run() {

                String content = HttpManager.getUrlContent(xmlAddr);

                XmlPullParser parser = Xml.newPullParser();
                int eventType;
                String tag = "";
                String text = "";
                Sala salaCurenta = null;
                List<Sala> saliNoi = new ArrayList<>();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

                try {
                    parser.setInput(new StringReader(content));
                    eventType = parser.getEventType();

                    while(eventType != XmlPullParser.END_DOCUMENT) {
                        tag = parser.getName();
                        switch (eventType) {
                            case XmlPullParser.START_TAG:
                                if("sala".equalsIgnoreCase(tag)) {
                                    salaCurenta = new Sala();
                                }
                                break;
                            case XmlPullParser.TEXT:
                                text = parser.getText();
                                break;
                            case XmlPullParser.END_TAG:
                                if (salaCurenta != null ) {
                                    if("sala".equalsIgnoreCase(tag)) {
                                        saliNoi.add(salaCurenta);
                                    }
                                    else if ("nume".equalsIgnoreCase(tag)) {
                                        salaCurenta.setNume(text);
                                    } else if ("numarAparate".equalsIgnoreCase(tag)) {
                                        salaCurenta.setNumarAparate(Integer.parseInt(text));
                                    } else if ("dataDeschidere".equalsIgnoreCase(tag)) {
                                        salaCurenta.setDataDeschidere(sdf.parse(text));
                                    } else if ("costAbonament".equalsIgnoreCase(tag)) {
                                        salaCurenta.setCostAbonament(Float.parseFloat(text));
                                    } else if ("strada".equalsIgnoreCase(tag)) {
                                        salaCurenta.setStrada(text);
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
                        saliNoi.forEach(s -> {
                            sali.add(s);
                            Toast.makeText(MainActivity.this, s.toString(), Toast.LENGTH_SHORT).show();
                        });
                    }
                });

            }
        }).start();
    }

    private void getCSV() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String content = HttpManager.getUrlContentForCSV(csvAddr);

                Sala salaCurent = new Sala();
                List<Sala> saliNoi = new ArrayList<>();

                BufferedReader reader = new BufferedReader(new StringReader(content));
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String linie = "";
                try {
                    while ((linie = reader.readLine()) != null) {
                        String[] tokens = linie.split(",");
                        salaCurent.setNume(tokens[0]);
                        salaCurent.setNumarAparate(Integer.parseInt(tokens[1]));
                        salaCurent.setCostAbonament(Float.parseFloat(tokens[2]));
                        salaCurent.setDataDeschidere(sdf.parse(tokens[3]));
                        salaCurent.setStrada(tokens[4]);

                        saliNoi.add(salaCurent);
                        salaCurent = new Sala();
                    }
                } catch (IOException | ParseException e) {
                    throw new RuntimeException(e);
                }

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        saliNoi.forEach(s -> {
                            sali.add(s);
                            Toast.makeText(MainActivity.this, s.toString(), Toast.LENGTH_SHORT).show();
                        });
                    }
                });

            }
        }).start();
    }

}