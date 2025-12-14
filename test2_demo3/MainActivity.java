package com.example.dam_test2_training3;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Xml;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupMenu;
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

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    ListView listview;

    List<Test> teste;

    TesteAdapter adapter;

    private static final String jsonAddr = "https://pastebin.com/raw/YtjZfbEm";
    private static final String xmlAddr = "https://pastebin.com/raw/rZ1uKFZc";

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

        teste = new ArrayList<>();

        toolbar = findViewById(R.id.toolbar);
        listview = findViewById(R.id.listview);

        adapter = new TesteAdapter(MainActivity.this, R.layout.list_item, teste, this.getLayoutInflater());
        listview.setAdapter(adapter);

        setSupportActionBar(toolbar);

        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Test test = teste.get(position);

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
                                    TesteDB.getInstance(MainActivity.this).getTesteDAO().delete(test);
                                    incarcaDateDB();
                                }
                            });

                            AlertDialog dialog = builder.create();;
                            dialog.show();

                            return true;
                        }

                        return false;
                    }
                });

                popupMenu.show();

            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        this.getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.action_incarca_fisier) {
            getJson();
            return true;
        } else if (item.getItemId() == R.id.action_salveaza_date) {
            salveazaDateDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date) {
            incarcaDateDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date_ordonat) {
            incarcaDateOrdonateDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_date_dupa_cerinta) {
            incarcaDateDupaCerintaDB();
            return true;
        } else if (item.getItemId() == R.id.action_incarca_xml) {
            getXml();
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
                Type listType = new TypeToken<List<Test>>(){}.getType();

                List<Test> testeNoi = gson.fromJson(content, listType);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        testeNoi.forEach(t -> {
                            teste.add(t);
                            Toast.makeText(MainActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
                        });
                    }
                });

            }
        }).start();

    }

    private void salveazaDateDB() {
        TesteDB.getInstance(MainActivity.this).getTesteDAO().insert(teste);
        Toast.makeText(this, teste.size() + " elemente salvate in DB", Toast.LENGTH_SHORT).show();
    }

    private void incarcaDateDB() {
        teste.clear();
        List<Test> t = TesteDB.getInstance(MainActivity.this).getTesteDAO().getAll();
        teste.addAll(t);
        adapter.notifyDataSetChanged();
    }

    private void incarcaDateOrdonateDB() {
        teste.clear();
        List<Test> t = TesteDB.getInstance(MainActivity.this).getTesteDAO().getAllOrdered();
        teste.addAll(t);
        adapter.notifyDataSetChanged();
        Toast.makeText(this, "Elemente ordonate desc dupa medie", Toast.LENGTH_SHORT).show();
    }

    private void incarcaDateDupaCerintaDB() {
        teste.clear();
        List<Test> t = TesteDB.getInstance(MainActivity.this).getTesteDAO().getAllMedie(6.2f);
        teste.addAll(t);
        adapter.notifyDataSetChanged();
        Toast.makeText(this, "Elemente dupa cerinta medie", Toast.LENGTH_SHORT).show();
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
                Test testCurr = null;
                List<Test> testeNoi = new ArrayList<>();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                try {
                    parser.setInput(new StringReader(content));
                    eventType = parser.getEventType();

                    while(eventType != XmlPullParser.END_DOCUMENT) {
                        tag = parser.getName();
                        switch (eventType) {
                            case XmlPullParser.START_TAG:
                                if("test".equalsIgnoreCase(tag)) {
                                    testCurr = new Test();
                                }
                                break;
                            case XmlPullParser.TEXT:
                                text = parser.getText();
                                break;
                            case XmlPullParser.END_TAG:
                                if(testCurr != null) {

                                    if("test".equalsIgnoreCase(tag)) {
                                        testeNoi.add(testCurr);
                                    } else if ("materie".equalsIgnoreCase(tag)) {
                                        testCurr.setMaterie(text);
                                    } else if ("nrExercitii".equalsIgnoreCase(tag)) {
                                        testCurr.setNrExercitii(Integer.parseInt(text));
                                    } else if ("dataTest".equalsIgnoreCase(tag)) {
                                        testCurr.setDataTest(sdf.parse(text));
                                    } else if ("medie".equalsIgnoreCase(tag)) {
                                        testCurr.setMedie(Float.parseFloat(text));
                                    } else if ("profesor".equalsIgnoreCase(tag)) {
                                        testCurr.setProfesor(text);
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
                        testeNoi.forEach(t -> {
                            teste.add(t);
                            Toast.makeText(MainActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
                        });
                    }
                });

            }
        }).start();
    }

}