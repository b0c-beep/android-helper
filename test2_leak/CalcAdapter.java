package com.example.dam_test2_training_leaked;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CalcAdapter extends ArrayAdapter<Calculator> {

    Context context;
    int resource;
    List<Calculator> objects;
    LayoutInflater inflater;

    public CalcAdapter(@NonNull Context context, int resource, @NonNull List<Calculator> objects, LayoutInflater inflater) {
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

        Calculator calc = objects.get(position);

        TextView tvId = view.findViewById(R.id.tvId);
        TextView tvProd = view.findViewById(R.id.tvProducator);
        TextView tvFrecv = view.findViewById(R.id.tvFrecv);

        tvId.setText(String.valueOf(calc.getId()));
        tvProd.setText(calc.getProducator());
        tvFrecv.setText(String.valueOf(calc.getFrecventaProcesor()));

        return view;
    }
}
