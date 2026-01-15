package com.example.Pt6_Ferre_Roger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pt6_ferre_roger.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class TeamsActivity extends AppCompatActivity implements TeamsAdapter.OnTeamClickListener {

    private RecyclerView recyclerView;
    private TeamsAdapter adapter;
    private ProgressBar progressBar;
    private String league;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teams);

        league = getIntent().getStringExtra("league");
        if (league == null) {
            Toast.makeText(this, "Error: No s'ha especificat la lliga", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        setTitle(league.toUpperCase());

        recyclerView = findViewById(R.id.recyclerViewTeams);
        progressBar = findViewById(R.id.progressBar);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TeamsAdapter(this);
        recyclerView.setAdapter(adapter);

        if (isInternetAvailable()) {
            loadTeams();
        } else {
            Toast.makeText(this, R.string.error_no_internet, Toast.LENGTH_LONG).show();
        }
    }

    private void loadTeams() {
        progressBar.setVisibility(View.VISIBLE);

        new Thread(() -> {
            try {
                String baseUrl = getBaseUrl();
                String urlString = baseUrl + league + ".json";

                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(connection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();

                    Gson gson = new Gson();
                    Type listType = new TypeToken<ArrayList<Team>>(){}.getType();
                    List<Team> teams = gson.fromJson(response.toString(), listType);

                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        if (teams != null && !teams.isEmpty()) {
                            adapter.setTeams(teams);
                        } else {
                            Toast.makeText(this, "No s'han trobat equips", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_LONG).show();
                    });
                }

                connection.disconnect();

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, R.string.error_loading_data + ": " + e.getMessage(), 
                                 Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }

    private String getBaseUrl() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        return prefs.getString(getString(R.string.pref_base_url_key), 
                             getString(R.string.pref_base_url_default));
    }

    private boolean isInternetAvailable() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        }
        return false;
    }

    @Override
    public void onTeamClick(Team team) {
        Intent intent = new Intent(this, TeamDetailActivity.class);
        intent.putExtra("league", league);
        intent.putExtra("teamCode", team.getCode());
        intent.putExtra("teamName", team.getName());
        startActivity(intent);
    }
}
