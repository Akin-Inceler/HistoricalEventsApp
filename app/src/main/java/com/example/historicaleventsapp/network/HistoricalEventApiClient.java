package com.example.historicaleventsapp.network;

import com.example.historicaleventsapp.model.HistoricalEventModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class HistoricalEventApiClient {

    public ArrayList<HistoricalEventModel> getHistoricalEvents(int month, int day) throws Exception {

        String urlString =
                "https://byabbe.se/on-this-day/" +
                        month +
                        "/" +
                        day +
                        "/events.json";

        URL url = new URL(urlString);

        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

        StringBuilder response = new StringBuilder();

        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        JSONObject jsonObject =
                new JSONObject(response.toString());

        JSONArray eventsArray =
                jsonObject.getJSONArray("events");

        ArrayList<HistoricalEventModel> eventList =
                new ArrayList<>();

        for (int i = 0; i < eventsArray.length(); i++) {

            JSONObject eventObject =
                    eventsArray.getJSONObject(i);

            String year =
                    eventObject.getString("year");

            String description =
                    eventObject.getString("description");

            eventList.add(
                    new HistoricalEventModel(
                            year,
                            description
                    )
            );
        }

        connection.disconnect();

        return eventList;
    }
}