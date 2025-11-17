package com.example.BocMarioAdrian1085;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.w3c.dom.Text;

import java.util.List;

public class ClubAdapter extends ArrayAdapter<ClubFitness> {

    private Context context;
    private int resource;
    private List<ClubFitness> objects;
    private LayoutInflater inflater;

    public ClubAdapter(@NonNull Context context, int resource, @NonNull List<ClubFitness> objects, LayoutInflater inflater) {
        super(context, resource, objects);

        this.context = context;
        this.resource = resource;
        this.objects = objects;
        this.inflater = inflater;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = inflater.inflate(resource, parent, false);

        ClubFitness club = objects.get(position);

        TextView nume = view.findViewById(R.id.textNume);
        TextView pret = view.findViewById(R.id.textPret);
        TextView aparate = view.findViewById(R.id.textAparate);

        nume.setText(club.getNume());
        pret.setText(String.valueOf(club.getPretAbonament()));
        aparate.setText(String.valueOf(club.getTotalAparate()));

        return view;
    }
}
