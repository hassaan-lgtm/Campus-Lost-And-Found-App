package com.example.campus_app;

import android.content.Intent;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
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
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "About selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_logout) {
            Toast.makeText(this, "Logout selected", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        // Setup Toolbar for Options Menu (3 Dots)
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (toolbar.getOverflowIcon() != null) {
                int whiteColor = ContextCompat.getColor(this, android.R.color.white);
                toolbar.getOverflowIcon().setColorFilter(new BlendModeColorFilter(whiteColor, BlendMode.SRC_IN));
            }
        }

        // Initialize RecyclerView
        recyclerRecentItems = findViewById(R.id.recyclerRecentItems);
        recyclerRecentItems.setLayoutManager(new LinearLayoutManager(this));

        // Create ArrayList
        itemList = new ArrayList<>();
        itemList.add(new Item("Black Wallet", "Found near Library", "Found", "University Library", "🔑"));
        itemList.add(new Item("HP Laptop", "Missing since Monday", "Lost", "Computer Lab", "💻"));
        itemList.add(new Item("Headphones", "Found on a classroom desk", "Found", "Block A", "🎧"));
        itemList.add(new Item("Student ID Card", "Lost during lunch break", "Lost", "University Cafeteria", "🪪"));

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