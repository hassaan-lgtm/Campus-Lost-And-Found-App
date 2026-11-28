package com.example.campus_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.pr), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int paddingSide = (int) (24 * v.getResources().getDisplayMetrics().density);
            v.setPadding(systemBars.left + paddingSide, systemBars.top, systemBars.right + paddingSide, systemBars.bottom);
            return insets;
        });
        TextView tv = findViewById(R.id.tvRegister);
        if (tv != null) {
            tv.setOnClickListener(v -> {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            });
        }

        TextView tvForgot = findViewById(R.id.tvForgotPassword);
        if (tvForgot != null) {
            tvForgot.setOnClickListener(v -> {
                Intent intent = new Intent(LoginActivity.this, ForgotPassword.class);
                startActivity(intent);
            });
        }

        Button signIn = findViewById(R.id.btnLogin);
        signIn.setOnClickListener(v -> {
            EditText email = findViewById(R.id.etEmailUsername);
            EditText password = findViewById(R.id.etPassword);
            String e_mail = email.getText().toString().trim();
            String pass = password.getText().toString().trim();
            if (e_mail.isEmpty()) {
                email.setError("Name is required");
                email.requestFocus();
                return;
            }
            if (pass.isEmpty()) {
                password.setError("Password is required");
                password.requestFocus();
                return;
            }

            if (pass.length() < 8) {
                password.setError("Password must be at least 8 characters");
                password.requestFocus();
                return;
            }
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();
        });
    }
}