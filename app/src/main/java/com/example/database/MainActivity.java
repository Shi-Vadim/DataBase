package com.example.database;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.list_products);

        Button btnFood = findViewById(R.id.btn_food);
        Button btnClothes = findViewById(R.id.btn_clothes);
        Button btnToys = findViewById(R.id.btn_toys);

        btnFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showProducts("Еда");
            }
        });

        btnClothes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showProducts("Одежда");
            }
        });

        btnToys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showProducts("Игрушки");
            }
        });

        showProducts("Еда");
    }

    private void showProducts(String category) {
        ArrayList<Product> products = dbHelper.getProductsByCategory(category);
        ProductAdapter adapter = new ProductAdapter(this, products);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}