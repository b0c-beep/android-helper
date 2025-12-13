package com.example.dam_test2_training;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class MasinaAdapter extends ArrayAdapter<Masina> {
    Context context;
    int resource;
    List<Masina> objects;
    LayoutInflater inflater;

    public MasinaAdapter(@NonNull Context context, int resource, @NonNull List<Masina> objects, LayoutInflater inflater) {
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

        Masina masina = objects.get(position);

        TextView tvId = view.findViewById(R.id.tvId);
        TextView tvProducator = view.findViewById(R.id.tvProducator);
        TextView tvModel = view.findViewById(R.id.tvModel);

        tvId.setText(String.valueOf(masina.getId()));
        tvProducator.setText(masina.getProducator());
        tvModel.setText(masina.getModel());

        return view;
    }
}
