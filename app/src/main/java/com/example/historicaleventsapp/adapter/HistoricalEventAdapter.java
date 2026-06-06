package com.example.historicaleventsapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.historicaleventsapp.R;
import com.example.historicaleventsapp.model.HistoricalEventModel;

import java.net.URLEncoder;
import java.util.ArrayList;

public class HistoricalEventAdapter
        extends RecyclerView.Adapter<HistoricalEventAdapter.EventViewHolder> {

    private ArrayList<HistoricalEventModel> eventList;
    private Context context;

    public HistoricalEventAdapter(ArrayList<HistoricalEventModel> eventList) {
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        context = parent.getContext();

        View view = LayoutInflater
                .from(context)
                .inflate(
                        R.layout.item_historical_event,
                        parent,
                        false
                );

        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull EventViewHolder holder,
            int position
    ) {
        HistoricalEventModel event = eventList.get(position);

        holder.yearText.setText(event.getYear());
        holder.descriptionText.setText(event.getDescription());

        holder.itemView.setOnClickListener(v -> {
            try {
                String query = event.getDescription();

                String encodedQuery =
                        URLEncoder.encode(query, "UTF-8");

                String wikipediaUrl =
                        "https://en.wikipedia.org/w/index.php?search=" + encodedQuery;

                Intent intent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(wikipediaUrl)
                );

                context.startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(
                        context,
                        "Could not open Wikipedia",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    static class EventViewHolder
            extends RecyclerView.ViewHolder {

        TextView yearText;
        TextView descriptionText;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);

            yearText = itemView.findViewById(R.id.yearText);
            descriptionText = itemView.findViewById(R.id.descriptionText);
        }
    }
}