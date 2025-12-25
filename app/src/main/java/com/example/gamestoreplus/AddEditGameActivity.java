package com.example.gamestoreplus;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditGameActivity extends AppCompatActivity {

    private EditText etTitle, etCategory, etPrice, etDescription, etUrl;
    private Button btnSave;
    private TextView tvPageTitle;
    private GameDatabaseHelper dbHelper;
    private boolean isEdit = false;
    private int gameId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_game);

        dbHelper = new GameDatabaseHelper(this);

        tvPageTitle = findViewById(R.id.tv_page_title);
        etTitle = findViewById(R.id.et_title);
        etCategory = findViewById(R.id.et_category);
        etPrice = findViewById(R.id.et_price);
        etDescription = findViewById(R.id.et_description);
        etUrl = findViewById(R.id.et_url);
        btnSave = findViewById(R.id.btn_save);

        Intent intent = getIntent();
        isEdit = intent.getBooleanExtra("isEdit", false);

        if (isEdit) {
            tvPageTitle.setText("Edit Game");
            gameId = intent.getIntExtra("gameId", -1);
            etTitle.setText(intent.getStringExtra("title"));
            etCategory.setText(intent.getStringExtra("category"));
            etPrice.setText(String.valueOf(intent.getDoubleExtra("price", 0.0)));
            etDescription.setText(intent.getStringExtra("description"));
            etUrl.setText(intent.getStringExtra("url"));
        }

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String url = etUrl.getText().toString().trim();

            if (title.isEmpty() || category.isEmpty() || priceStr.isEmpty() || description.isEmpty() || url.isEmpty()) {
                Toast.makeText(AddEditGameActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                Toast.makeText(AddEditGameActivity.this, "Invalid Price", Toast.LENGTH_SHORT).show();
                return;
            }

            Game game = new Game(gameId, title, category, price, description, url);

            if (isEdit) {
                dbHelper.updateGame(game);
                Toast.makeText(AddEditGameActivity.this, "Game Updated", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.addGame(game);
                Toast.makeText(AddEditGameActivity.this, "Game Added", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
}
