package com.example.gamestoreplus;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class GameAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Game> games;

    public GameAdapter(Context context, ArrayList<Game> games) {
        this.context = context;
        this.games = games;
    }

    @Override
    public int getCount() { return games.size(); }

    @Override
    public Object getItem(int position) { return games.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_game, parent, false);
        }

        Game currentGame = games.get(position);

        TextView txtTitle = convertView.findViewById(R.id.txt_title);
        TextView txtCategory = convertView.findViewById(R.id.txt_category);
        TextView txtPrice = convertView.findViewById(R.id.txt_price);
        ImageView imgGame = convertView.findViewById(R.id.img_game);

        txtTitle.setText(currentGame.getTitle());
        txtCategory.setText(currentGame.getCategory());
        txtPrice.setText(currentGame.getPrice() + " TND");


        if (currentGame.getTitle().contains("FIFA")) {
            imgGame.setImageResource(android.R.drawable.ic_menu_my_calendar);
        } else if (currentGame.getTitle().contains("War")) {
            imgGame.setImageResource(android.R.drawable.stat_sys_warning);
        } else {
            imgGame.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        return convertView;
    }
}