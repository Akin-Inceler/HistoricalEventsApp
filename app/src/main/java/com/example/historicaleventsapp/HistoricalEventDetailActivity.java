package com.example.historicaleventsapp;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.historicaleventsapp.adapter.HistoricalEventAdapter;
import com.example.historicaleventsapp.controller.HistoricalEventController;
import com.example.historicaleventsapp.model.HistoricalEventModel;
import com.example.historicaleventsapp.utils.NetworkUtils;

import java.util.ArrayList;

public class HistoricalEventDetailActivity extends AppCompatActivity {

    private TextView dateText;
    private TextView messageText;
    private RecyclerView eventsRecyclerView;
    private ProgressBar progressBar;
    private Button backButton;
    private Button shareButton;

    private HistoricalEventController controller;

    private int month;
    private int day;

    private String sharedEventsText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historical_event_detail);

        dateText = findViewById(R.id.dateText);
        messageText = findViewById(R.id.messageText);
        eventsRecyclerView = findViewById(R.id.eventsRecyclerView);
        progressBar = findViewById(R.id.progressBar);
        backButton = findViewById(R.id.backButton);
        shareButton = findViewById(R.id.shareButton);

        eventsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        backButton.setOnClickListener(v -> finish());

        shareButton.setOnClickListener(v -> {
            if (sharedEventsText.isEmpty()) {
                Toast.makeText(this, "No events to share", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, sharedEventsText);

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Share Historical Events"
                    )
            );
        });

        controller = new HistoricalEventController();

        month = getIntent().getIntExtra("month", 1);
        day = getIntent().getIntExtra("day", 1);

        dateText.setText(day + "/" + month);
        messageText.setText("");

        if (!NetworkUtils.isInternetAvailable(this)) {
            progressBar.setVisibility(View.GONE);
            messageText.setText("No internet connection");
            Toast.makeText(this, "No internet connection", Toast.LENGTH_LONG).show();
            return;
        }

        new FetchEventsTask().execute();
    }

    private class FetchEventsTask extends AsyncTask<Void, Void, ArrayList<HistoricalEventModel>> {

        private String errorMessage = "Unknown error";

        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            messageText.setText("Loading historical events...");
        }

        @Override
        protected ArrayList<HistoricalEventModel> doInBackground(Void... voids) {
            try {
                return controller.fetchHistoricalEvents(month, day);
            } catch (Exception e) {
                if (e.getMessage() != null) {
                    errorMessage = e.getMessage();
                }
                return null;
            }
        }

        @Override
        protected void onPostExecute(ArrayList<HistoricalEventModel> events) {
            progressBar.setVisibility(View.GONE);

            if (events == null) {
                messageText.setText("Could not load historical events.");
                Toast.makeText(
                        HistoricalEventDetailActivity.this,
                        errorMessage,
                        Toast.LENGTH_LONG
                ).show();
                return;
            }

            if (events.isEmpty()) {
                messageText.setText("No historical events found for this date.");
                return;
            }

            messageText.setText(events.size() + " events found");

            HistoricalEventAdapter adapter =
                    new HistoricalEventAdapter(events);

            eventsRecyclerView.setAdapter(adapter);

            StringBuilder builder = new StringBuilder();

            builder.append("Historical Events - ")
                    .append(day)
                    .append("/")
                    .append(month)
                    .append("\n\n");

            for (HistoricalEventModel event : events) {
                builder.append(event.getYear())
                        .append(" - ")
                        .append(event.getDescription())
                        .append("\n\n");
            }

            sharedEventsText = builder.toString();
        }
    }
}