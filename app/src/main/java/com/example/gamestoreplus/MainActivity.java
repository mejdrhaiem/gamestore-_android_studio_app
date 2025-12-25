package com.example.gamestoreplus;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GameDatabaseHelper dbHelper;
    ListView listView;
    ArrayList<Game> gamesList;
    GameAdapter adapter;
    private static final String TAG = "LifeCycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: Called");

        dbHelper = new GameDatabaseHelper(this);
        listView = findViewById(R.id.games_list_view);
        gamesList = new ArrayList<>();



        listView.setOnItemClickListener((parent, view, position, id) -> {
            Game selectedGame = gamesList.get(position);
            Intent intent = new Intent(MainActivity.this, GameDetailActivity.class);
            intent.putExtra("TITRE", selectedGame.getTitle());
            intent.putExtra("DESC", selectedGame.getDescription());
            intent.putExtra("PRIX", selectedGame.getPrice());
            intent.putExtra("URL", selectedGame.getUrl());
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_admin_login) {
            Intent intent = new Intent(this, AdminLoginActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadGamesFromDB(); // This was missing!
        Log.d(TAG, "onResume: Data Loaded");
    }

    private void loadGamesFromDB() {
        Cursor cursor = dbHelper.getAllGames();
        gamesList.clear();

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

        adapter = new GameAdapter(this, gamesList);
        listView.setAdapter(adapter);
    }



    @Override
    protected void onStart() { super.onStart(); Log.d(TAG, "onStart"); }


    @Override
    protected void onPause() { super.onPause(); Log.d(TAG, "onPause"); }
    @Override
    protected void onStop() { super.onStop(); Log.d(TAG, "onStop"); }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");


    }
}