package com.example.Pt6_Ferre_Roger;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.bumptech.glide.Glide;
import com.example.pt6_ferre_roger.R;
import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TeamDetailActivity extends AppCompatActivity {

    private TextView tvTeamName;
    private TextView tvTitles;
    private TextView tvStadium;
    private ImageView imgShield;
    private ProgressBar progressBar;

    private String league;
    private String teamCode;
    private String teamName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_detail);

        league = getIntent().getStringExtra("league");
        teamCode = getIntent().getStringExtra("teamCode");
        teamName = getIntent().getStringExtra("teamName");

        if (league == null || teamCode == null) {
            Toast.makeText(this, "Error: Dades incompletes", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        setTitle(teamName);

        tvTeamName = findViewById(R.id.tvTeamName);
        tvTitles = findViewById(R.id.tvTitles);
        tvStadium = findViewById(R.id.tvStadium);
        imgShield = findViewById(R.id.imgShield);
        progressBar = findViewById(R.id.progressBar);

        tvTeamName.setText(teamName);

        if (isInternetAvailable()) {
            loadTeamDetails();
        } else {
            Toast.makeText(this, R.string.error_no_internet, Toast.LENGTH_LONG).show();
        }
    }

    private void loadTeamDetails() {
        progressBar.setVisibility(View.VISIBLE);

        new Thread(() -> {
            try {
                String baseUrl = getBaseUrl();
                String urlString = baseUrl + league + "/" + teamCode.toLowerCase() + ".json";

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
                    TeamDetail teamDetail = gson.fromJson(response.toString(), TeamDetail.class);

                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        if (teamDetail != null) {
                            displayTeamDetails(teamDetail);
                        } else {
                            Toast.makeText(this, "No s'han trobat detalls", Toast.LENGTH_SHORT).show();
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

    private void displayTeamDetails(TeamDetail teamDetail) {
        tvTitles.setText(String.valueOf(teamDetail.getTitles()));
        tvStadium.setText(teamDetail.getStadium());

        if (teamDetail.getShield() != null && !teamDetail.getShield().isEmpty()) {
            Glide.with(this)
                    .load(teamDetail.getShield())
                    .placeholder(R.mipmap.ic_launcher)
                    .error(R.mipmap.ic_launcher)
                    .into(imgShield);
        }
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
}
