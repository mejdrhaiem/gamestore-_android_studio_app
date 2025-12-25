package com.example.gamestoreplus;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GameDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_detail);


        String title = getIntent().getStringExtra("TITRE");
        String desc = getIntent().getStringExtra("DESC");
        double price = getIntent().getDoubleExtra("PRIX", 0.0);
        String url = getIntent().getStringExtra("URL");

        // Initialize  Views
        TextView txtTitle = findViewById(R.id.detail_title);
        TextView txtDesc = findViewById(R.id.detail_desc);
        TextView txtPrice = findViewById(R.id.detail_price);
        ImageView imgGame = findViewById(R.id.detail_image);
        LinearLayout dynamicContainer = findViewById(R.id.dynamic_buttons_container);


        txtTitle.setText(title);
        txtDesc.setText(desc);
        txtPrice.setText(String.format("%.2f TND", price));

        // Logic for image selection (Simulated database icons)
        if (title != null && title.contains("FIFA")) {
            imgGame.setImageResource(android.R.drawable.ic_menu_my_calendar);
        } else if (title != null && title.contains("War")) {
            imgGame.setImageResource(android.R.drawable.stat_sys_warning);
        } else {
            imgGame.setImageResource(android.R.drawable.ic_menu_gallery);
        }


        setupActionButtons(dynamicContainer, title, price, url);
    }


    private void setupActionButtons(LinearLayout container, String title, double price, String url) {


        Button btnWeb = new Button(this);
        btnWeb.setText("Visiter le site officiel");
        btnWeb.setBackgroundColor(Color.parseColor("#2C3E50"));
        btnWeb.setTextColor(Color.WHITE);
        btnWeb.setTypeface(null, Typeface.BOLD);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 130);
        params.setMargins(0, 30, 0, 10);
        btnWeb.setLayoutParams(params);

        btnWeb.setOnClickListener(v -> {
            if (url != null && !url.isEmpty()) {
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(webIntent);
            } else {
                Toast.makeText(this, "Lien non disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // -
        Button btnShare = new Button(this);
        btnShare.setText("Partager ce jeu");
        btnShare.setBackgroundColor(Color.parseColor("#E67E22")); // Accent Orange
        btnShare.setTextColor(Color.WHITE);
        btnShare.setTypeface(null, Typeface.BOLD);

        LinearLayout.LayoutParams shareParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 130);
        shareParams.setMargins(0, 10, 0, 10);
        btnShare.setLayoutParams(shareParams);

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareMessage = "Regarde ce jeu sur GameStore+ : " + title +
                    "\nPrix: " + price + " TND\nPlus d'infos: " + url;
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Partager via..."));
        });


        container.addView(btnWeb);
        container.addView(btnShare);
    }
}