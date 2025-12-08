package com.example.BocMarioAdrian1085.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.BocMarioAdrian1085.R;
import com.example.BocMarioAdrian1085.adapters.CustomAdapterAvion;
import com.example.BocMarioAdrian1085.models.Avion;
import com.example.BocMarioAdrian1085.repos.AvioaneDB;
import com.example.BocMarioAdrian1085.repos.AvioaneRepo;
import com.example.BocMarioAdrian1085.repos.LoggedInUsernameRepo;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class AppActivity extends AppCompatActivity {

    TextView textView;
    FloatingActionButton backButton;
    FloatingActionButton optionsButton;
    ListView listViewAvioane;

    ArrayList<Avion> avioane = new ArrayList<>();

    ArrayAdapter<Avion> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listViewAvioane = findViewById(R.id.listViewAvioane);
//        adapter = new CustomAdapterAvion(AppActivity.this,
//                AvioaneRepo.getInstance().getAvioane());
        adapter = new CustomAdapterAvion(AppActivity.this,
                avioane);
        listViewAvioane.setAdapter(adapter);

        loadAvioaneFromDb();

        registerForContextMenu(listViewAvioane);

        Intent intent = getIntent();
        String username;
        if (intent != null && intent.hasExtra("USERNAME")) {
            username = intent.getStringExtra("USERNAME");
            LoggedInUsernameRepo.getInstance().setUsername(username);
        } else {
            username = LoggedInUsernameRepo.getInstance().getUsername();
        }

        textView = findViewById(R.id.textViewGreeting);
        if(username == null || username.isEmpty())
            username = "Vizitator";
        String textViewGreeting = getString(R.string.text_greeting, username);
        textView.setText(textViewGreeting);

        backButton = findViewById(R.id.backButton);
        optionsButton = findViewById(R.id.optionsButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent newIntent = new Intent(AppActivity.this, LoginActivity.class);
                startActivity(newIntent);
            }
        });

        optionsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu menu = new PopupMenu(AppActivity.this, v);
                menu.getMenuInflater().inflate(R.menu.context_menu_app_options, menu.getMenu());
                menu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if (item.getItemId() == R.id.action_add) {
                            Intent newIntent = new Intent(AppActivity.this, AddActivity.class);
                            startActivity(newIntent);
                            return true;
                        }

                        if(item.getItemId() == R.id.action_json_local) {
                            Intent newIntent = new Intent(AppActivity.this, JsonLocalActivity.class);
                            startActivity(newIntent);
                            return true;
                        }

                        if(item.getItemId() == R.id.action_json_internet) {
                            Intent newIntent = new Intent(AppActivity.this, JsonInternetActivity.class);
                            startActivity(newIntent);
                            return true;
                        }

                        if(item.getItemId() == R.id.action_xml_local) {
                            Intent newIntent = new Intent(AppActivity.this, XmlLocalActivity.class);
                            startActivity(newIntent);
                            return true;
                        }

                        if(item.getItemId() == R.id.action_xml_internet) {
                            Intent newIntent = new Intent(AppActivity.this, XmlInternetActivity.class);
                            startActivity(newIntent);
                            return true;
                        }

                        return false;
                    }
                });

                menu.show();
            }
        });

    }

    private void loadAvioaneFromDb() {
        avioane.clear();
        List<Avion> avdb = AvioaneDB.getInstance(this.getApplicationContext()).getAvioaneDao().getAll();
        avioane.addAll(avdb);
        adapter.notifyDataSetChanged();
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadAvioaneFromDb();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        if(v.getId() == R.id.listViewAvioane) {
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.context_menu_listview_avion, menu);
        }
    }


    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.action_stergeAvion) {
            AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
            int position = info.position;
            Avion avion = adapter.getItem(position);
//            AvioaneRepo.getInstance().deleteAvion(avion);
            AvioaneDB.getInstance(this).getAvioaneDao().delete(avion);
            loadAvioaneFromDb();
            adapter.notifyDataSetChanged();
        }

        return super.onContextItemSelected(item);
    }

}