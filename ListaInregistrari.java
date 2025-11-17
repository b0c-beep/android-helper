package com.example.BocMarioAdrian1085;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ListaInregistrari extends AppCompatActivity {

    ListView listView;
    FloatingActionButton butonBack;
    ArrayList<ClubFitness> lista;
    ArrayAdapter<ClubFitness> adapter;
    ClubAdapter clubAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_inregistrari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lista = new ArrayList<>();
        Intent intent = getIntent();

        lista =(ArrayList<ClubFitness>) intent.getSerializableExtra("LISTA");


        butonBack = findViewById(R.id.butonBack);
        listView = findViewById(R.id.listView);

        //adapter = new ArrayAdapter<>(ListaInregistrari.this, android.R.layout.simple_list_item_1, lista);
        //listView.setAdapter(adapter);

        clubAdapter = new ClubAdapter(ListaInregistrari.this, R.layout.list_item, lista, this.getLayoutInflater());
        listView.setAdapter(clubAdapter);




        butonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListaInregistrari.this, ProbaPracticaI_BocMarioAdrian1085.class);
                intent.putExtra("LISTA", lista);
                startActivity(intent);
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                showDialogDelete(position);
                return true;
            }
        });
    }

    public void showDialogDelete(int pos) {
        AlertDialog dialog = new AlertDialog.Builder(ListaInregistrari.this)
                .setTitle("Stergere element")
                .setMessage("Esti sigur ca vrei sa stergi acest element?")
                .setPositiveButton("DA", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        lista.remove(pos);
                        //adapter.notifyDataSetChanged();
                        clubAdapter.notifyDataSetChanged();
                        dialog.dismiss();
                    }
                })
                .setNegativeButton("NU", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .create();
        dialog.show();
    }
}