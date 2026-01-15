package com.example.Pt6_Ferre_Roger;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pt6_ferre_roger.R;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupLeagueImage(R.id.imgSpain, "spain");
        setupLeagueImage(R.id.imgEngland, "england");
        setupLeagueImage(R.id.imgItaly, "italy");
        setupLeagueImage(R.id.imgGermany, "germany");
        setupLeagueImage(R.id.imgFrance, "france");
    }

    private void setupLeagueImage(int imageViewId, String league) {
        ImageView imageView = findViewById(imageViewId);
        imageView.setOnClickListener(v -> {
            if (isInternetAvailable()) {
                openTeamsActivity(league);
            } else {
                Toast.makeText(this, R.string.error_no_internet, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void openTeamsActivity(String league) {
        Intent intent = new Intent(this, com.example.Pt6_Ferre_Roger.TeamsActivity.class);
        intent.putExtra("league", league);
        startActivity(intent);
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
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
