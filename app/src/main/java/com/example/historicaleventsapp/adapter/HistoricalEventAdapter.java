package com.example.historicaleventsapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.historicaleventsapp.R;
import com.example.historicaleventsapp.model.HistoricalEventModel;

import java.util.ArrayList;

public class HistoricalEventAdapter
        extends RecyclerView.Adapter<HistoricalEventAdapter.EventViewHolder> {

    private ArrayList<HistoricalEventModel> eventList;

    public HistoricalEventAdapter(ArrayList<HistoricalEventModel> eventList) {
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater
                .from(parent.getContext())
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
        HistoricalEventModel event =
                eventList.get(position);

        holder.yearText.setText(event.getYear());
        holder.descriptionText.setText(event.getDescription());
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

            yearText =
                    itemView.findViewById(R.id.yearText);

            descriptionText =
                    itemView.findViewById(R.id.descriptionText);
        }
    }
}