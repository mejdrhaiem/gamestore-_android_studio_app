package com.example.gamestoreplus;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class GameDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "GameStore.db";
    private static final int DATABASE_VERSION = 3; // Version augmentée
    private static final String TABLE_GAMES = "games";
    private static final String TABLE_ADMINS = "admins";

    public GameDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        try {
            // Création de la table games
            String createTable = "CREATE TABLE " + TABLE_GAMES + " (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "title TEXT, " +
                    "category TEXT, " +
                    "price REAL, " +
                    "description TEXT, " +
                    "url TEXT)";
            db.execSQL(createTable);

            // Création de la table admins
            String createAdminsTable = "CREATE TABLE " + TABLE_ADMINS + " (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT UNIQUE, " +
                    "password TEXT)";
            db.execSQL(createAdminsTable);

            // Insertion de données de test pour les jeux
            insertData(db, "FIFA 24", "Sport", 120.0, "Le jeu de football ultime.", "https://www.ea.com/games/fifa");
            insertData(db, "God of War", "Action", 140.0, "Kratos affronte les dieux nordiques.", "https://www.playstation.com");
            insertData(db, "Super Mario", "Aventure", 90.0, "Mario sauve la princesse Peach.", "https://www.nintendo.com");

            // Insertion d'un admin par défaut
            ContentValues adminValues = new ContentValues();
            adminValues.put("username", "admin");
            adminValues.put("password", "admin123");
            db.insert(TABLE_ADMINS, null, adminValues);

        } catch (Exception e) {
            Log.e("DB_ERROR", "Erreur création table", e);
        }
    }

    private void insertData(SQLiteDatabase db, String title, String cat, double price, String desc, String url) {
        ContentValues cv = new ContentValues();
        cv.put("title", title);
        cv.put("category", cat);
        cv.put("price", price);
        cv.put("description", desc);
        cv.put("url", url);
        db.insert(TABLE_GAMES, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GAMES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADMINS);
        onCreate(db);
    }

    public Cursor getAllGames() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_GAMES, null);
    }

    // Vérifier les identifiants admin
    public boolean checkAdmin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ADMINS + " WHERE username=? AND password=?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Ajouter un jeu
    public long addGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", game.getTitle());
        cv.put("category", game.getCategory());
        cv.put("price", game.getPrice());
        cv.put("description", game.getDescription());
        cv.put("url", game.getUrl());
        return db.insert(TABLE_GAMES, null, cv);
    }

    // Mettre à jour un jeu
    public int updateGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", game.getTitle());
        cv.put("category", game.getCategory());
        cv.put("price", game.getPrice());
        cv.put("description", game.getDescription());
        cv.put("url", game.getUrl());
        return db.update(TABLE_GAMES, cv, "id=?", new String[]{String.valueOf(game.getId())});
    }

    // Supprimer un jeu
    public void deleteGame(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_GAMES, "id=?", new String[]{String.valueOf(id)});
    }
}
