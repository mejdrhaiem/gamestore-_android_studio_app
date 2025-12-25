package com.example.gamestoreplus;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class AdminGameAdapter extends ArrayAdapter<Game> {

    private Context context;
    private ArrayList<Game> games;
    private GameDatabaseHelper dbHelper;
    private Runnable refreshCallback;

    public AdminGameAdapter(Context context, ArrayList<Game> games, GameDatabaseHelper dbHelper, Runnable refreshCallback) {
        super(context, 0, games);
        this.context = context;
        this.games = games;
        this.dbHelper = dbHelper;
        this.refreshCallback = refreshCallback;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_admin_game, parent, false);
        }

        Game game = getItem(position);

        TextView tvTitle = convertView.findViewById(R.id.tv_game_title);
        TextView tvPrice = convertView.findViewById(R.id.tv_game_price);
        Button btnEdit = convertView.findViewById(R.id.btn_edit);
        Button btnDelete = convertView.findViewById(R.id.btn_delete);

        tvTitle.setText(game.getTitle());
        tvPrice.setText("Price: $" + game.getPrice());

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditGameActivity.class);
            intent.putExtra("isEdit", true);
            intent.putExtra("gameId", game.getId());
            intent.putExtra("title", game.getTitle());
            intent.putExtra("category", game.getCategory());
            intent.putExtra("price", game.getPrice());
            intent.putExtra("description", game.getDescription());
            intent.putExtra("url", game.getUrl());
            context.startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Game")
                    .setMessage("Are you sure you want to delete " + game.getTitle() + "?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        dbHelper.deleteGame(game.getId());
                        Toast.makeText(context, "Game Deleted", Toast.LENGTH_SHORT).show();
                        if (refreshCallback != null) {
                            refreshCallback.run();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        return convertView;
    }
}
