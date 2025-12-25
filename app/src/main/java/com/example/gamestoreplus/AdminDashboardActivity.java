package com.example.gamestoreplus;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {

    private ListView listView;
    private Button btnAddGame;
    private GameDatabaseHelper dbHelper;
    private ArrayList<Game> gamesList;
    private AdminGameAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        dbHelper = new GameDatabaseHelper(this);
        listView = findViewById(R.id.lv_admin_games);
        btnAddGame = findViewById(R.id.btn_add_game);

        btnAddGame.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, AddEditGameActivity.class);
            intent.putExtra("isEdit", false);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGames();
    }

    private void loadGames() {
        gamesList = new ArrayList<>();
        Cursor cursor = dbHelper.getAllGames();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                gamesList.add(new Game(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3),
                        cursor.getString(4),
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter = new AdminGameAdapter(this, gamesList, dbHelper, this::loadGames);
        listView.setAdapter(adapter);
    }
}
