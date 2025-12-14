package com.example.dam_test2_training3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class TesteAdapter extends ArrayAdapter<Test> {

    Context context;
    int resource;
    List<Test> objects;
    LayoutInflater inflater;

    public TesteAdapter(@NonNull Context context, int resource, @NonNull List<Test> objects, LayoutInflater inflater) {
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

        Test test = objects.get(position);

        TextView tvId = view.findViewById(R.id.tvId);
        TextView tvMaterie = view.findViewById(R.id.tvMaterie);
        TextView tvMedie = view.findViewById(R.id.tvMedie);

        tvId.setText(String.valueOf(test.getId()));
        tvMaterie.setText(test.getMaterie());
        tvMedie.setText(String.valueOf(test.getMedie()));

        return view;
    }
}
