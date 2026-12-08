package com.example.campus_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_app.adapters.ItemAdapter;
import com.example.campus_app.models.Item;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {


    private RecyclerView recyclerRecentItems;
    private ItemAdapter itemAdapter;
    private ArrayList<Item> itemList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        // Initialize RecyclerView
        recyclerRecentItems = findViewById(R.id.recyclerRecentItems);

        recyclerRecentItems.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Create ArrayList
        itemList = new ArrayList<>();

        // Add items
        itemList.add(new Item(
                "Black Wallet",
                "Found near Library",
                "Found",
                "University Library",
                "🔑"
        ));

        itemList.add(new Item(
                "HP Laptop",
                "Missing since Monday",
                "Lost",
                "Computer Lab",
                "💻"
        ));

        itemList.add(new Item(
                "Headphones",
                "Found on a classroom desk",
                "Found",
                "Block A",
                "🎧"
        ));

        itemList.add(new Item(
                "Student ID Card",
                "Lost during lunch break",
                "Lost",
                "University Cafeteria",
                "🪪"
        ));

        // Connect Adapter
        itemAdapter = new ItemAdapter(itemList);
        recyclerRecentItems.setAdapter(itemAdapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnLogout = findViewById(R.id.btnLogout);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }
}