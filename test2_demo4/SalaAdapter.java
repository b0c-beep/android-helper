package com.example.dam_test2_training4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class SalaAdapter extends ArrayAdapter<Sala> {

    Context context;
    int resource;
    List<Sala> objects;
    LayoutInflater inflater;

    public SalaAdapter(@NonNull Context context, int resource, @NonNull List<Sala> objects, LayoutInflater inflater) {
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

        Sala s = objects.get(position);

        TextView tvId = view.findViewById(R.id.tvId);
        TextView tvNume = view.findViewById(R.id.tvNume);
        TextView tvNumarAparate = view.findViewById(R.id.tvNumarAparate);

        tvId.setText(String.valueOf(s.getId()));
        tvNume.setText(s.getNume());
        tvNumarAparate.setText(String.valueOf(s.getNumarAparate()));

        return view;
    }
}
