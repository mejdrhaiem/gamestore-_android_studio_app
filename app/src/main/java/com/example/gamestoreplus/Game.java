package com.example.gamestoreplus;

public class Game {
    private int id;
    private String title;
    private String category;
    private double price;
    private String description;
    private String url; // Lien pour l'intent implicite

    public Game(int id, String title, String category, double price, String description, String url) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.price = price;
        this.description = description;
        this.url = url;
    }

    public Game(String title, String category, double price, String description, String url) {
        this(-1, title, category, price, description, url);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getUrl() { return url; }
}